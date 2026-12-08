package net.veroxuniverse.samurai_dynasty.entity.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.golem.IronGolem;
import net.minecraft.world.entity.animal.allay.Allay;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.npc.villager.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.Vec3;
import net.veroxuniverse.samurai_dynasty.client.entities.EnenraDispatcher;

import java.util.EnumSet;

public class EnenraEntity extends Monster {

    public static final double CHARGE_SPEED = 0.7D;
    public static final double HOVER_SPEED = 0.35D;
    public static final double WANDER_SPEED = 0.2D;
    public static final double HOVER_DISTANCE = 4.5D;
    public static final double HOVER_HEIGHT = 1.5D;
    public static final int ATTACK_COOLDOWN = 30;
    public static final int MAX_CHARGE_TICKS = 40;
    public static final int WANDER_RANGE = 7;
    public static final int MIN_GROUND_HEIGHT = 1;
    public static final int MAX_GROUND_HEIGHT = 4;

    private static final int ANIMATION_SWITCH_DELAY = 6;
    private static final double MOVING_THRESHOLD = 0.0004D;

    private static final EntityDataAccessor<Boolean> DATA_CHARGING =
            SynchedEntityData.defineId(EnenraEntity.class, EntityDataSerializers.BOOLEAN);

    public final EnenraDispatcher dispatcher;

    private boolean animationMoving;
    private int movingStateTicks;

    public EnenraEntity(EntityType<? extends Monster> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
        this.dispatcher = new EnenraDispatcher(this);
        this.moveControl = new EnenraMoveControl(this);
        this.xpReward = 5;
    }

    public static AttributeSupplier setAttributes() {
        return Monster.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20.0D)
                .add(Attributes.ATTACK_DAMAGE, 3.0f)
                .add(Attributes.ATTACK_SPEED, 0.2f)
                .add(Attributes.FOLLOW_RANGE, 24.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.23f).build();
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_CHARGING, false);
    }

    public boolean isCharging() {
        return this.entityData.get(DATA_CHARGING);
    }

    public void setCharging(boolean charging) {
        this.entityData.set(DATA_CHARGING, charging);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new EnenraAttackGoal(this));
        this.goalSelector.addGoal(2, new EnenraWanderGoal(this));
        this.goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, AbstractVillager.class, false));
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, IronGolem.class, true));
        this.targetSelector.addGoal(4, new NearestAttackableTargetGoal<>(this, Allay.class, true));
    }

    @Override
    protected boolean isAffectedByBlocks() {
        return !this.isRemoved();
    }

    @Override
    public void tick() {
        this.noPhysics = true;
        super.tick();
        this.noPhysics = false;
        this.setNoGravity(true);

        if (this.level().isClientSide()) {
            updateAnimation();
        }
    }

    private void updateAnimation() {
        double dx = this.getX() - this.xo;
        double dy = this.getY() - this.yo;
        double dz = this.getZ() - this.zo;
        boolean moving = this.isCharging() || dx * dx + dy * dy + dz * dz > MOVING_THRESHOLD;

        if (moving != this.animationMoving) {
            this.movingStateTicks++;
            if (this.movingStateTicks >= ANIMATION_SWITCH_DELAY) {
                this.animationMoving = moving;
                this.movingStateTicks = 0;
            }
        } else {
            this.movingStateTicks = 0;
        }

        if (this.animationMoving) {
            this.dispatcher.fly();
        } else {
            this.dispatcher.idle();
        }
    }

    private boolean isSunBurnTick() {
        if (!this.level().isClientSide() && this.level().environmentAttributes().getValue(EnvironmentAttributes.MONSTERS_BURN, this.position())) {
            float br = this.getLightLevelDependentMagicValue();
            BlockPos roundedPos = BlockPos.containing(this.getX(), this.getEyeY(), this.getZ());
            boolean isInNonBurnableBlock = this.isInWaterOrRain() || this.isInPowderSnow || this.wasInPowderSnow;
            if (br > 0.5F && this.random.nextFloat() * 30.0F < (br - 0.4F) * 2.0F && !isInNonBurnableBlock && this.level().canSeeSky(roundedPos)) {
                return true;
            }
        }

        return false;
    }

    @Override
    public void aiStep() {
        if (this.isAlive() && this.isSunBurnTick()) {
            this.igniteForSeconds(8);
        }

        if (this.level().isClientSide()) {
            for (int i = 0; i < 2; ++i) {
                this.level().addParticle(ParticleTypes.SMOKE,
                        this.getRandomX(0.3D), this.getRandomY(), this.getRandomZ(0.3D), 0.0D, 0.0D, 0.0D);
            }
            if (this.random.nextInt(3) == 0) {
                this.level().addParticle(ParticleTypes.LARGE_SMOKE,
                        this.getRandomX(0.25D), this.getY() + this.random.nextDouble() * 0.6D, this.getRandomZ(0.25D),
                        0.0D, 0.01D, 0.0D);
            }
        }

        super.aiStep();
    }

    @Override
    public boolean causeFallDamage(double pFallDistance, float pMultiplier, DamageSource pSource) {
        return false;
    }

    @Override
    protected void checkFallDamage(double y, boolean onGround, BlockState state, BlockPos pos) {
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.VEX_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource damageSourceIn) {
        return SoundEvents.VEX_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.VEX_DEATH;
    }

    @Override
    protected float getSoundVolume() {
        return 0.4F;
    }

    private static int surfaceHeight(Level level, double x, double z) {
        return level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Mth.floor(x), Mth.floor(z));
    }

    static class EnenraMoveControl extends MoveControl {

        private final EnenraEntity enenra;

        EnenraMoveControl(EnenraEntity enenra) {
            super(enenra);
            this.enenra = enenra;
        }

        @Override
        public void tick() {
            if (this.operation != Operation.MOVE_TO) {
                return;
            }
            Vec3 delta = new Vec3(this.wantedX - this.enenra.getX(), this.wantedY - this.enenra.getY(), this.wantedZ - this.enenra.getZ());
            double distance = delta.length();
            if (distance < this.enenra.getBoundingBox().getSize()) {
                this.operation = Operation.WAIT;
                this.enenra.setDeltaMovement(this.enenra.getDeltaMovement().scale(0.5D));
                return;
            }

            this.enenra.setDeltaMovement(this.enenra.getDeltaMovement().add(delta.scale(this.speedModifier * 0.05D / distance)));

            LivingEntity target = this.enenra.getTarget();
            if (target == null) {
                Vec3 motion = this.enenra.getDeltaMovement();
                this.enenra.setYRot(-((float) Mth.atan2(motion.x, motion.z)) * Mth.RAD_TO_DEG);
            } else {
                double tx = target.getX() - this.enenra.getX();
                double tz = target.getZ() - this.enenra.getZ();
                this.enenra.setYRot(-((float) Mth.atan2(tx, tz)) * Mth.RAD_TO_DEG);
            }
            this.enenra.yBodyRot = this.enenra.getYRot();
        }
    }

    static class EnenraAttackGoal extends Goal {

        private final EnenraEntity enenra;
        private int cooldown;
        private int chargeTicks;
        private boolean charging;
        private double orbitAngle;
        private double orbitDirection = 1.0D;

        EnenraAttackGoal(EnenraEntity enenra) {
            this.enenra = enenra;
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            LivingEntity target = this.enenra.getTarget();
            return target != null && target.isAlive();
        }

        @Override
        public boolean canContinueToUse() {
            return this.canUse();
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }

        @Override
        public void start() {
            LivingEntity target = this.enenra.getTarget();
            this.cooldown = this.adjustedTickDelay(20);
            this.charging = false;
            this.orbitDirection = this.enenra.getRandom().nextBoolean() ? 1.0D : -1.0D;
            if (target != null) {
                this.orbitAngle = Math.atan2(this.enenra.getZ() - target.getZ(), this.enenra.getX() - target.getX());
            }
        }

        @Override
        public void stop() {
            this.charging = false;
            this.enenra.setCharging(false);
        }

        @Override
        public void tick() {
            LivingEntity target = this.enenra.getTarget();
            if (target == null) {
                return;
            }
            this.enenra.getLookControl().setLookAt(target, 30.0F, 30.0F);

            if (this.charging) {
                tickCharge(target);
            } else {
                tickHover(target);
            }
        }

        private void tickCharge(LivingEntity target) {
            this.chargeTicks++;
            Vec3 eye = target.getEyePosition();
            this.enenra.getMoveControl().setWantedPosition(eye.x, eye.y - 0.8D, eye.z, CHARGE_SPEED);

            if (this.enenra.getBoundingBox().inflate(0.3D).intersects(target.getBoundingBox())) {
                this.enenra.doHurtTarget(getServerLevel(this.enenra), target);
                endCharge(target);
            } else if (this.chargeTicks > MAX_CHARGE_TICKS) {
                endCharge(target);
            }
        }

        private void tickHover(LivingEntity target) {
            RandomSource random = this.enenra.getRandom();
            this.cooldown--;
            this.orbitAngle += 0.04D * this.orbitDirection;
            if (random.nextInt(120) == 0) {
                this.orbitDirection = -this.orbitDirection;
            }

            double x = target.getX() + Math.cos(this.orbitAngle) * HOVER_DISTANCE;
            double z = target.getZ() + Math.sin(this.orbitAngle) * HOVER_DISTANCE;
            double y = target.getY() + HOVER_HEIGHT + Math.sin(this.enenra.tickCount * 0.1D) * 0.5D;
            this.enenra.getMoveControl().setWantedPosition(x, y, z, HOVER_SPEED);

            if (this.cooldown <= 0 && this.enenra.distanceToSqr(target) < 256.0D) {
                this.charging = true;
                this.chargeTicks = 0;
                this.enenra.setCharging(true);
                this.enenra.dispatcher.attack();
                this.enenra.playSound(SoundEvents.VEX_CHARGE, 1.0F, 0.8F);
            }
        }

        private void endCharge(LivingEntity target) {
            this.charging = false;
            this.enenra.setCharging(false);
            this.cooldown = ATTACK_COOLDOWN + this.enenra.getRandom().nextInt(20);
            this.orbitAngle = Math.atan2(this.enenra.getZ() - target.getZ(), this.enenra.getX() - target.getX());

            Vec3 away = this.enenra.position().subtract(target.position());
            Vec3 flat = new Vec3(away.x, 0.0D, away.z);
            Vec3 direction = flat.lengthSqr() < 1.0E-4D ? new Vec3(1.0D, 0.0D, 0.0D) : flat.normalize();
            Vec3 retreat = target.position().add(direction.scale(HOVER_DISTANCE + 1.5D)).add(0.0D, HOVER_HEIGHT + 1.0D, 0.0D);
            this.enenra.getMoveControl().setWantedPosition(retreat.x, retreat.y, retreat.z, HOVER_SPEED * 1.5D);
        }
    }

    static class EnenraWanderGoal extends Goal {

        private final EnenraEntity enenra;

        EnenraWanderGoal(EnenraEntity enenra) {
            this.enenra = enenra;
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            return this.enenra.getTarget() == null
                    && !this.enenra.getMoveControl().hasWanted()
                    && this.enenra.getRandom().nextInt(reducedTickDelay(10)) == 0;
        }

        @Override
        public boolean canContinueToUse() {
            return false;
        }

        @Override
        public void start() {
            RandomSource random = this.enenra.getRandom();
            Level level = this.enenra.level();
            for (int attempt = 0; attempt < 4; attempt++) {
                double x = this.enenra.getX() + random.nextInt(WANDER_RANGE * 2 + 1) - WANDER_RANGE;
                double z = this.enenra.getZ() + random.nextInt(WANDER_RANGE * 2 + 1) - WANDER_RANGE;
                int ground = surfaceHeight(level, x, z);
                double y = ground + MIN_GROUND_HEIGHT + random.nextDouble() * (MAX_GROUND_HEIGHT - MIN_GROUND_HEIGHT);
                BlockPos pos = BlockPos.containing(x, y, z);
                if (level.isEmptyBlock(pos)) {
                    this.enenra.getMoveControl().setWantedPosition(x + 0.5D, y, z + 0.5D, WANDER_SPEED);
                    return;
                }
            }
        }
    }
}
