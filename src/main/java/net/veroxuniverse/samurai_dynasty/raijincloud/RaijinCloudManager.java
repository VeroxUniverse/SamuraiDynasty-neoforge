package net.veroxuniverse.samurai_dynasty.raijincloud;

import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Abilities;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.item.armor.RaijinSamuraiArmorItem;
import net.veroxuniverse.samurai_dynasty.network.RaijinCloudStatePayload;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@EventBusSubscriber(modid = SamuraiDynastyMod.MOD_ID)
public class RaijinCloudManager {

    private static final String FLIGHT_KEY = SamuraiDynastyMod.MOD_ID + ":raijin_cloud_flight";
    private static final float DRAIN_PER_TICK = 1.0F / 400.0F;
    private static final float SPRINT_DRAIN_MULTIPLIER = 2.5F;
    private static final float STORM_RIDER_BONUS_PER_LEVEL = 0.3F;
    public static final ResourceKey<Enchantment> STORM_RIDER = ResourceKey.create(Registries.ENCHANTMENT,
            ResourceLocation.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID, "storm_rider"));
    private static final float RECHARGE_PER_TICK = 1.0F / 300.0F;
    private static final float MIN_ENERGY_TO_START = 0.2F;
    private static final int LIFT_GRACE_TICKS = 10;
    private static final double LIFT_SPEED = 0.5D;
    private static final int SLOW_FALL_TICKS = 60;
    private static final double MOVE_THRESHOLD_SQR = 0.0004D;
    private static final double VERTICAL_THRESHOLD = 0.02D;

    private static final Map<UUID, CloudState> STATES = new HashMap<>();

    private static final class CloudState {
        private boolean active;
        private float energy = 1.0F;
        private int activeTicks;
        private Vec3 lastPos;
        private boolean sentActive;
        private float sentEnergy = -1.0F;
    }

    private static CloudState state(Player player) {
        return STATES.computeIfAbsent(player.getUUID(), id -> new CloudState());
    }

    public static boolean isFullSet(Player player) {
        for (EquipmentSlot slot : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
            if (!(player.getItemBySlot(slot).getItem() instanceof RaijinSamuraiArmorItem)) {
                return false;
            }
        }
        return true;
    }

    private static boolean canUse(ServerPlayer player) {
        return isFullSet(player) && !player.isSpectator() && !player.isPassenger() && player.isAlive();
    }

    public static void toggle(ServerPlayer player) {
        CloudState state = state(player);
        if (state.active) {
            deactivate(player, state);
            return;
        }
        if (!canUse(player)) {
            return;
        }
        if (state.energy < MIN_ENERGY_TO_START) {
            player.displayClientMessage(Component.translatable("message.samurai_dynasty.raijin_cloud.recharging"), true);
            return;
        }
        activate(player, state);
    }

    private static void activate(ServerPlayer player, CloudState state) {
        state.active = true;
        state.activeTicks = 0;
        state.lastPos = player.position();
        player.getPersistentData().putBoolean(FLIGHT_KEY, true);
        player.resetFallDistance();
        if (player.onGround()) {
            Vec3 motion = player.getDeltaMovement();
            player.setDeltaMovement(motion.x, LIFT_SPEED, motion.z);
            player.hurtMarked = true;
        } else {
            setFlight(player, true);
        }
        ServerLevel level = player.serverLevel();
        level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.LIGHTNING_BOLT_THUNDER, SoundSource.PLAYERS, 0.4F, 1.6F);
        level.sendParticles(ParticleTypes.CLOUD, player.getX(), player.getY(), player.getZ(), 16, 0.5D, 0.1D, 0.5D, 0.02D);
        sync(player, state, true);
    }

    private static void deactivate(ServerPlayer player, CloudState state) {
        state.active = false;
        state.activeTicks = 0;
        player.getPersistentData().remove(FLIGHT_KEY);
        if (!player.isSpectator()) {
            setFlight(player, false);
            if (!player.isCreative() && !player.onGround() && player.isAlive()) {
                player.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, SLOW_FALL_TICKS, 0, false, false, true));
            }
        }
        player.serverLevel().sendParticles(ParticleTypes.CLOUD, player.getX(), player.getY(), player.getZ(), 12, 0.5D, 0.1D, 0.5D, 0.02D);
        sync(player, state, true);
    }

    private static void setFlight(ServerPlayer player, boolean flying) {
        Abilities abilities = player.getAbilities();
        if (player.isCreative()) {
            if (flying && !abilities.flying) {
                abilities.flying = true;
                player.onUpdateAbilities();
            }
            return;
        }
        abilities.mayfly = flying;
        abilities.flying = flying;
        player.onUpdateAbilities();
    }

    private static void sync(ServerPlayer player, CloudState state, boolean force) {
        if (force || state.sentActive != state.active) {
            state.sentActive = state.active;
            state.sentEnergy = state.energy;
            PacketDistributor.sendToPlayersTrackingEntityAndSelf(player,
                    new RaijinCloudStatePayload(player.getId(), state.active, state.energy));
            return;
        }
        boolean full = state.energy >= 1.0F && state.sentEnergy < 1.0F;
        if (full || Math.abs(state.energy - state.sentEnergy) > 0.004F) {
            state.sentEnergy = state.energy;
            PacketDistributor.sendToPlayer(player, new RaijinCloudStatePayload(player.getId(), state.active, state.energy));
        }
    }

    private static int stormRiderLevel(ServerPlayer player) {
        Optional<Holder.Reference<Enchantment>> enchantment = player.registryAccess()
                .registryOrThrow(Registries.ENCHANTMENT).getHolder(STORM_RIDER);
        return enchantment.map(holder -> EnchantmentHelper.getEnchantmentLevel(holder, player)).orElse(0);
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        CloudState state = STATES.get(player.getUUID());
        if (state == null) {
            if (!isFullSet(player)) {
                return;
            }
            state = state(player);
        }
        Vec3 pos = player.position();
        if (state.active) {
            tickActive(player, state, pos);
        } else if (state.energy < 1.0F && player.onGround()) {
            state.energy = Math.min(1.0F, state.energy + RECHARGE_PER_TICK);
        }
        state.lastPos = pos;
        if (state.active || state.sentEnergy != state.energy) {
            sync(player, state, false);
        }
    }

    private static void tickActive(ServerPlayer player, CloudState state, Vec3 pos) {
        if (!canUse(player)) {
            deactivate(player, state);
            return;
        }
        state.activeTicks++;
        if (state.activeTicks > LIFT_GRACE_TICKS && player.onGround()) {
            deactivate(player, state);
            return;
        }
        if (!player.onGround() && !player.getAbilities().flying) {
            setFlight(player, true);
        }
        player.resetFallDistance();
        Vec3 last = state.lastPos == null ? pos : state.lastPos;
        double dx = pos.x - last.x;
        double dz = pos.z - last.z;
        double dy = pos.y - last.y;
        boolean moving = dx * dx + dz * dz > MOVE_THRESHOLD_SQR || Math.abs(dy) > VERTICAL_THRESHOLD;
        if (moving) {
            float drain = player.isSprinting() ? DRAIN_PER_TICK * SPRINT_DRAIN_MULTIPLIER : DRAIN_PER_TICK;
            drain /= 1.0F + STORM_RIDER_BONUS_PER_LEVEL * stormRiderLevel(player);
            state.energy = Math.max(0.0F, state.energy - drain);
            if (player.tickCount % 3 == 0) {
                player.serverLevel().sendParticles(ParticleTypes.CLOUD, player.getX(), player.getY() - 0.2D, player.getZ(),
                        1, 0.3D, 0.05D, 0.3D, 0.0D);
            }
        } else {
            state.energy = Math.min(1.0F, state.energy + RECHARGE_PER_TICK);
        }
        if (state.energy <= 0.0F) {
            deactivate(player, state);
        }
    }

    @SubscribeEvent
    public static void onStartTracking(PlayerEvent.StartTracking event) {
        if (event.getTarget() instanceof ServerPlayer target && event.getEntity() instanceof ServerPlayer tracker) {
            CloudState state = STATES.get(target.getUUID());
            if (state != null && state.active) {
                PacketDistributor.sendToPlayer(tracker, new RaijinCloudStatePayload(target.getId(), true, state.energy));
            }
        }
    }

    @SubscribeEvent
    public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player && player.getPersistentData().getBoolean(FLIGHT_KEY)) {
            player.getPersistentData().remove(FLIGHT_KEY);
            if (!player.isCreative() && !player.isSpectator()) {
                setFlight(player, false);
            }
        }
    }

    @SubscribeEvent
    public static void onLogout(PlayerEvent.PlayerLoggedOutEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            CloudState state = STATES.remove(player.getUUID());
            if (state != null && state.active) {
                player.getPersistentData().remove(FLIGHT_KEY);
                if (!player.isCreative() && !player.isSpectator()) {
                    setFlight(player, false);
                }
            }
        }
    }

    @SubscribeEvent
    public static void onDimensionChange(PlayerEvent.PlayerChangedDimensionEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            CloudState state = STATES.get(player.getUUID());
            if (state != null && state.active) {
                deactivate(player, state);
            }
        }
    }

    @SubscribeEvent
    public static void onDeath(LivingDeathEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            CloudState state = STATES.get(player.getUUID());
            if (state != null && state.active) {
                deactivate(player, state);
            }
        }
    }
}
