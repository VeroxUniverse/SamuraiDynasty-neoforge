package net.veroxuniverse.samurai_dynasty.event;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.ProjectileImpactEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.item.special.TenguYumiItem;

@EventBusSubscriber(modid = SamuraiDynastyMod.MOD_ID)
public class SpecialWeaponEvents {

    private static final int STRAIGHT_FLIGHT_TICKS = 60;
    private static final double GUST_STRENGTH = 1.2D;
    private static final int LEVITATION_TICKS = 20;

    @SubscribeEvent
    public static void onEntityTick(EntityTickEvent.Post event) {
        if (!(event.getEntity() instanceof AbstractArrow arrow) || !(arrow.level() instanceof ServerLevel level)) {
            return;
        }
        if (!arrow.getPersistentData().getBooleanOr(TenguYumiItem.WIND_ARROW_KEY, false)) {
            return;
        }
        if (arrow.tickCount > STRAIGHT_FLIGHT_TICKS && arrow.isNoGravity()) {
            arrow.setNoGravity(false);
        }
        if (arrow.getDeltaMovement().lengthSqr() > 0.04D && arrow.tickCount % 2 == 0) {
            level.sendParticles(ParticleTypes.CLOUD, arrow.getX(), arrow.getY(), arrow.getZ(), 1, 0.0D, 0.0D, 0.0D, 0.0D);
        }
    }

    @SubscribeEvent
    public static void onProjectileImpact(ProjectileImpactEvent event) {
        if (!(event.getProjectile() instanceof AbstractArrow arrow) || !(arrow.level() instanceof ServerLevel level)) {
            return;
        }
        if (!arrow.getPersistentData().getBooleanOr(TenguYumiItem.WIND_ARROW_KEY, false)) {
            return;
        }
        arrow.setNoGravity(false);
        if (!(event.getRayTraceResult() instanceof EntityHitResult hit) || !(hit.getEntity() instanceof LivingEntity target)) {
            return;
        }
        Entity owner = arrow.getOwner();
        if (owner == target) {
            return;
        }
        Vec3 push = arrow.getDeltaMovement().multiply(1.0D, 0.0D, 1.0D);
        if (push.lengthSqr() > 1.0E-4D) {
            push = push.normalize().scale(GUST_STRENGTH);
            target.push(push.x, 0.35D, push.z);
            target.syncVelocity = true;
        }
        target.addEffect(new MobEffectInstance(MobEffects.LEVITATION, LEVITATION_TICKS, 0), owner);
        level.sendParticles(ParticleTypes.CLOUD, target.getX(), target.getY() + target.getBbHeight() * 0.5D, target.getZ(), 12, 0.4D, 0.4D, 0.4D, 0.05D);
        level.playSound(null, target.getX(), target.getY(), target.getZ(), SoundEvents.ENDER_DRAGON_FLAP, SoundSource.PLAYERS, 0.8F, 1.6F);
    }
}
