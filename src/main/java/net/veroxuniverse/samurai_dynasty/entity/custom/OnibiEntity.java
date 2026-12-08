package net.veroxuniverse.samurai_dynasty.entity.custom;

import mod.azure.azurelib.util.MoveAnalysis;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.golem.IronGolem;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.skeleton.Skeleton;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;
import net.veroxuniverse.samurai_dynasty.client.entities.OnibiDispatcher;
import org.jetbrains.annotations.NotNull;

import java.util.EnumSet;

public class OnibiEntity extends Monster {

    private static final double MIN_HOVER_HEIGHT = 1.2D;
    private static final double MAX_HOVER_HEIGHT = 3.5D;

    public final OnibiDispatcher dispatcher;
    public final MoveAnalysis moveAnalysis;

    private boolean summoned;

    public OnibiEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.moveControl = new FlyingMoveControl(this, 20, true);
        this.setNoGravity(true);
        this.setPathfindingMalus(PathType.WATER, -1.0F);
        this.setPathfindingMalus(PathType.LAVA, 8.0F);
        this.setPathfindingMalus(PathType.FIRE_IN_NEIGHBOR, 0.0F);
        this.setPathfindingMalus(PathType.FIRE, 0.0F);
        this.xpReward = 10;
        this.dispatcher = new OnibiDispatcher(this);
        this.moveAnalysis = new MoveAnalysis(this);
    }

    public static AttributeSupplier setAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 8.0D)
                .add(Attributes.FLYING_SPEED, 0.35F)
                .add(Attributes.MOVEMENT_SPEED, 0.2F)
                .add(Attributes.ATTACK_DAMAGE, 4.0D)
                .add(Attributes.FOLLOW_RANGE, 48.0D).build();
    }

    @Override
    protected @NotNull PathNavigation createNavigation(@NotNull Level level) {
        FlyingPathNavigation navigation = new FlyingPathNavigation(this, level);
        navigation.setCanOpenDoors(false);
        navigation.setCanFloat(true);
        navigation.getNodeEvaluator().setCanPassDoors(true);
        return navigation;
    }

    public boolean isSummoned() {
        return this.summoned;
    }

    public void setSummoned(boolean summoned) {
        this.summoned = summoned;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.3D, true));
        this.goalSelector.addGoal(5, new HoverWanderGoal(this));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new HurtByTargetGoal(this) {
            @Override
            public boolean canUse() {
                return OnibiEntity.this.isSummoned() && super.canUse();
            }
        });
        this.targetSelector.addGoal(2, summonedTarget(Player.class));
        this.targetSelector.addGoal(3, summonedTarget(IronGolem.class));
        this.targetSelector.addGoal(4, summonedTarget(Zombie.class));
        this.targetSelector.addGoal(5, summonedTarget(Skeleton.class));
    }

    private <T extends LivingEntity> NearestAttackableTargetGoal<T> summonedTarget(Class<T> targetClass) {
        return new NearestAttackableTargetGoal<>(this, targetClass, false) {
            @Override
            public boolean canUse() {
                return OnibiEntity.this.isSummoned() && super.canUse();
            }
        };
    }

    @Override
    public void tick() {
        super.tick();
        moveAnalysis.update();

        if (this.level().isClientSide()) {
            if (moveAnalysis.isMoving()) {
                dispatcher.walk();
            } else {
                dispatcher.idle();
            }
        } else if (this.getNavigation().isDone() && this.getTarget() == null) {
            Vec3 motion = this.getDeltaMovement();
            double bob = Mth.sin(this.tickCount * 0.08F) * 0.006D;
            double groundY = this.level().getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, this.getBlockX(), this.getBlockZ());
            double height = this.getY() - groundY;
            double correction = height < MIN_HOVER_HEIGHT ? 0.02D : (height > MAX_HOVER_HEIGHT ? -0.02D : 0.0D);
            this.setDeltaMovement(motion.x * 0.9D, motion.y * 0.8D + bob + correction, motion.z * 0.9D);
        }
    }

    @Override
    public void aiStep() {
        if (this.level().isClientSide()) {
            if (this.random.nextInt(3) == 0) {
                this.level().addParticle(ParticleTypes.END_ROD, this.getRandomX(0.25D), this.getRandomY(), this.getRandomZ(0.25D), 0.0D, 0.0D, 0.0D);
            }
        }
        super.aiStep();
    }

    @Override
    public boolean causeFallDamage(double fallDistance, float multiplier, @NotNull DamageSource source) {
        return false;
    }

    @Override
    protected void checkFallDamage(double y, boolean onGround, @NotNull BlockState state, @NotNull BlockPos pos) {
    }

    @Override
    public boolean isSensitiveToWater() {
        return true;
    }

    @Override
    public boolean doHurtTarget(ServerLevel level, @NotNull Entity entity) {
        if (!super.doHurtTarget(level, entity)) {
            return false;
        }
        if (entity instanceof LivingEntity) {
            entity.igniteForSeconds(5);
        }
        return true;
    }

    @Override
    public boolean removeWhenFarAway(double distance) {
        return !this.summoned && super.removeWhenFarAway(distance);
    }

    @Override
    protected void addAdditionalSaveData(@NotNull ValueOutput tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Summoned", this.summoned);
    }

    @Override
    protected void readAdditionalSaveData(@NotNull ValueInput tag) {
        super.readAdditionalSaveData(tag);
        this.summoned = tag.getBooleanOr("Summoned", false);
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.ALLAY_AMBIENT_WITHOUT_ITEM;
    }

    @Override
    protected SoundEvent getHurtSound(@NotNull DamageSource source) {
        return SoundEvents.ALLAY_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.ALLAY_DEATH;
    }

    @Override
    protected float getSoundVolume() {
        return 0.2F;
    }

    @Override
    public boolean isPushable() {
        return true;
    }

    @Override
    protected void doPush(@NotNull Entity entity) {
        if (!(entity instanceof Player)) {
            super.doPush(entity);
        }
    }

    public boolean isFlying() {
        return true;
    }

    @Override
    public @NotNull Vec3 getLeashOffset() {
        return new Vec3(0.0D, 0.5F * this.getEyeHeight(), this.getBbWidth() * 0.4F);
    }

    static class HoverWanderGoal extends Goal {
        private final OnibiEntity onibi;

        HoverWanderGoal(OnibiEntity onibi) {
            this.onibi = onibi;
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            return this.onibi.getTarget() == null && this.onibi.getNavigation().isDone() && this.onibi.getRandom().nextInt(60) == 0;
        }

        @Override
        public boolean canContinueToUse() {
            return this.onibi.getTarget() == null && this.onibi.getNavigation().isInProgress();
        }

        @Override
        public void start() {
            Vec3 target = this.findTarget();
            if (target != null) {
                this.onibi.getNavigation().moveTo(target.x, target.y, target.z, 0.7D);
            }
        }

        private Vec3 findTarget() {
            for (int attempt = 0; attempt < 10; attempt++) {
                double x = this.onibi.getX() + (this.onibi.getRandom().nextDouble() * 2.0D - 1.0D) * 10.0D;
                double z = this.onibi.getZ() + (this.onibi.getRandom().nextDouble() * 2.0D - 1.0D) * 10.0D;
                int groundY = this.onibi.level().getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Mth.floor(x), Mth.floor(z));
                double y = groundY + MIN_HOVER_HEIGHT + this.onibi.getRandom().nextDouble() * (MAX_HOVER_HEIGHT - MIN_HOVER_HEIGHT);
                BlockPos pos = BlockPos.containing(x, y, z);
                if (this.onibi.level().isEmptyBlock(pos) && this.onibi.level().getFluidState(pos.below()).isEmpty()) {
                    return new Vec3(x, y, z);
                }
            }
            return null;
        }
    }
}
