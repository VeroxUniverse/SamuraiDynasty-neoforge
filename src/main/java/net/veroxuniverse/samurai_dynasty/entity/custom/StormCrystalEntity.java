package net.veroxuniverse.samurai_dynasty.entity.custom;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

public class StormCrystalEntity extends Entity {

    private static final double HEAL_RADIUS = 32.0D;
    private static final int HEAL_INTERVAL = 10;
    private static final float HEAL_AMOUNT = 1.0F;

    public int time;

    public StormCrystalEntity(EntityType<? extends StormCrystalEntity> type, Level level) {
        super(type, level);
        this.blocksBuilding = true;
        this.time = this.random.nextInt(100000);
        this.setNoGravity(true);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.@NotNull Builder builder) {
    }

    @Override
    public void tick() {
        this.time++;
        super.tick();
        if (this.level() instanceof ServerLevel serverLevel && this.tickCount % HEAL_INTERVAL == 0) {
            this.healBosses(serverLevel);
        }
    }

    private void healBosses(ServerLevel level) {
        AABB area = this.getBoundingBox().inflate(HEAL_RADIUS);
        for (LivingEntity boss : level.getEntitiesOfClass(LivingEntity.class, area, StormCrystalEntity::isStormBoss)) {
            if (!boss.isAlive() || boss.getHealth() >= boss.getMaxHealth()) {
                continue;
            }
            boss.heal(HEAL_AMOUNT);
            Vec3 from = this.position().add(0.0D, 1.6D, 0.0D);
            Vec3 to = boss.position().add(0.0D, boss.getBbHeight() * 0.5D, 0.0D);
            int steps = (int) Math.max(4, from.distanceTo(to) * 1.5D);
            for (int i = 0; i <= steps; i++) {
                Vec3 point = from.lerp(to, (double) i / steps);
                level.sendParticles(ParticleTypes.ELECTRIC_SPARK, point.x, point.y, point.z, 1, 0.05D, 0.05D, 0.05D, 0.0D);
            }
        }
    }

    public static boolean isStormBoss(Entity entity) {
        return entity instanceof RaijinEntity || entity instanceof FujinEntity;
    }

    @Override
    public boolean isPickable() {
        return true;
    }

    @Override
    public boolean hurtServer(@NotNull ServerLevel serverLevel, @NotNull DamageSource source, float amount) {
        if (this.isInvulnerableToBase(source) || source.is(DamageTypeTags.IS_LIGHTNING) || isStormBoss(source.getEntity())) {
            return false;
        }
        if (!this.isRemoved()) {
            this.remove(RemovalReason.KILLED);
            serverLevel.explode(this, this.getX(), this.getY(), this.getZ(), 3.0F, Level.ExplosionInteraction.NONE);
            LightningBolt bolt = EntityTypes.LIGHTNING_BOLT.create(serverLevel, EntitySpawnReason.TRIGGERED);
            if (bolt != null) {
                bolt.snapTo(this.getX(), this.getY(), this.getZ());
                bolt.setVisualOnly(true);
                serverLevel.addFreshEntity(bolt);
            }
            serverLevel.playSound(null, this.blockPosition(), SoundEvents.AMETHYST_CLUSTER_BREAK, SoundSource.HOSTILE, 2.0F, 0.6F);
        }
        return true;
    }

    @Override
    public void kill(@NotNull ServerLevel level) {
        this.remove(RemovalReason.KILLED);
        super.kill(level);
    }

    @Override
    public boolean shouldRenderAtSqrDistance(double distance) {
        return super.shouldRenderAtSqrDistance(distance) || distance < 16384.0D;
    }

    @Override
    protected void readAdditionalSaveData(@NotNull ValueInput tag) {
    }

    @Override
    protected void addAdditionalSaveData(@NotNull ValueOutput tag) {
    }
}
