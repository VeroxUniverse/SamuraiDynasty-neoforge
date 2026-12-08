package net.veroxuniverse.samurai_dynasty.entity.custom;

import mod.azure.azurelib.util.MoveAnalysis;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PlayerRideableJumping;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowOwnerGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.SitWhenOrderedToGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.SwingAnimation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;
import net.veroxuniverse.samurai_dynasty.client.entities.TamedKitsuneDispatcher;
import net.veroxuniverse.samurai_dynasty.entity.goals.AnimatedMeleeAttackGoal;
import net.veroxuniverse.samurai_dynasty.entity.variant.KitsuneVariant;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class TamedKitsuneEntity extends TamableAnimal implements PlayerRideableJumping {

    private static final EntityDataAccessor<Integer> DATA_ID_TYPE_VARIANT =
            SynchedEntityData.defineId(TamedKitsuneEntity.class, EntityDataSerializers.INT);

    private static final double SPRINT_MULTIPLIER = 1.6D;
    private static final float STRAFE_FACTOR = 0.5F;
    private static final float BACKWARD_FACTOR = 0.25F;
    private static final double MIN_JUMP = 0.55D;
    private static final double MAX_JUMP = 0.95D;
    private static final double DOUBLE_JUMP = 0.75D;
    private static final double JUMP_FORWARD_BOOST = 0.35D;
    public static final float SAFE_FALL_DISTANCE = 12.0F;
    public static final float RIDER_HEIGHT = 1.05F;
    public static final float RIDER_FORWARD_OFFSET = 0.0F;
    private static final float HEAL_AMOUNT = 10.0F;

    public final TamedKitsuneDispatcher dispatcher;
    public final MoveAnalysis moveAnalysis;

    private int pendingJumpPower = -1;
    private boolean doubleJumpUsed = false;
    private boolean wasMoving = false;
    private int movingStateTicks = 0;
    private static final int ANIMATION_SWITCH_DELAY = 6;

    public TamedKitsuneEntity(EntityType<? extends TamableAnimal> entityType, Level level) {
        super(entityType, level);
        this.dispatcher = new TamedKitsuneDispatcher(this);
        this.moveAnalysis = new MoveAnalysis(this);
    }

    public static AttributeSupplier setAttributes() {
        return TamableAnimal.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 60.0D)
                .add(Attributes.ATTACK_DAMAGE, 8.0D)
                .add(Attributes.FOLLOW_RANGE, 25.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.3D)
                .add(Attributes.STEP_HEIGHT, 1.0D)
                .build();
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new SitWhenOrderedToGoal(this));
        this.goalSelector.addGoal(2, new AnimatedMeleeAttackGoal<>(this, 1.3D, true, (entity, target) -> entity.dispatcher.attack()));
        this.goalSelector.addGoal(3, new FollowOwnerGoal(this, 1.3D, 10.0F, 3.0F));
        this.goalSelector.addGoal(4, new WaterAvoidingRandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(5, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(6, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new OwnerHurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new OwnerHurtTargetGoal(this));
        this.targetSelector.addGoal(3, new HurtByTargetGoal(this));
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_ID_TYPE_VARIANT, 0);
    }

    public KitsuneVariant getVariant() {
        return KitsuneVariant.byId(this.entityData.get(DATA_ID_TYPE_VARIANT) & 255);
    }

    public void setVariant(KitsuneVariant variant) {
        this.entityData.set(DATA_ID_TYPE_VARIANT, variant.getId() & 255);
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("Variant", this.entityData.get(DATA_ID_TYPE_VARIANT));
    }

    @Override
    protected void readAdditionalSaveData(ValueInput tag) {
        super.readAdditionalSaveData(tag);
        this.entityData.set(DATA_ID_TYPE_VARIANT, tag.getIntOr("Variant", 0));
    }

    @Override
    public void tick() {
        super.tick();
        this.moveAnalysis.update();

        if (this.level().isClientSide()) {
            boolean moving = this.moveAnalysis.isMovingHorizontally() && this.onGround();
            if (moving != this.wasMoving) {
                this.movingStateTicks++;
                if (this.movingStateTicks >= ANIMATION_SWITCH_DELAY) {
                    this.wasMoving = moving;
                    this.movingStateTicks = 0;
                }
            } else {
                this.movingStateTicks = 0;
            }
            if (this.isInSittingPose() && !this.isVehicle()) {
                this.dispatcher.sit();
            } else if (this.wasMoving) {
                this.dispatcher.walk();
            } else {
                this.dispatcher.idle();
            }
        }

        if (this.isVehicle()) {
            for (Entity passenger : this.getIndirectPassengers()) {
                passenger.resetFallDistance();
            }
        }
    }

    @Override
    protected void customServerAiStep(ServerLevel level) {
        super.customServerAiStep(level);
        if (this.isVehicle()) {
            this.setTarget(null);
            this.getNavigation().stop();
        }
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (stack.is(Items.COOKED_CHICKEN) && this.getHealth() < this.getMaxHealth()) {
            if (!this.level().isClientSide()) {
                this.heal(HEAL_AMOUNT);
                if (!player.getAbilities().instabuild) {
                    stack.shrink(1);
                }
                this.playSound(SoundEvents.FOX_EAT, 1.0F, 0.6F);
            }
            return InteractionResult.SUCCESS;
        }

        if (!this.isOwnedBy(player) || hand != InteractionHand.MAIN_HAND) {
            return super.mobInteract(player, hand);
        }

        if (player.isSecondaryUseActive()) {
            if (!this.level().isClientSide()) {
                boolean sit = !this.isOrderedToSit();
                this.setOrderedToSit(sit);
                this.setInSittingPose(sit);
                this.getNavigation().stop();
                this.setTarget(null);
            }
            return InteractionResult.SUCCESS;
        }

        if (!this.isVehicle() && !this.isBaby()) {
            if (!this.level().isClientSide()) {
                this.setOrderedToSit(false);
                this.setInSittingPose(false);
                this.getNavigation().stop();
                this.setTarget(null);
                player.setYRot(this.getYRot());
                player.setXRot(this.getXRot());
                player.startRiding(this);
            }
            return InteractionResult.SUCCESS;
        }

        return super.mobInteract(player, hand);
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return stack.is(Items.COOKED_CHICKEN);
    }

    @Override
    public boolean canFallInLove() {
        return false;
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob otherParent) {
        return null;
    }

    @Nullable
    @Override
    public LivingEntity getControllingPassenger() {
        if (this.getFirstPassenger() instanceof Player player) {
            return player;
        }
        return super.getControllingPassenger();
    }

    @Override
    protected void tickRidden(Player player, Vec3 travelVector) {
        super.tickRidden(player, travelVector);
        this.setRot(player.getYRot(), player.getXRot() * 0.5F);
        this.yRotO = this.yBodyRot = this.yHeadRot = this.getYRot();

        if (this.onGround()) {
            this.doubleJumpUsed = false;
        }

        if (this.pendingJumpPower >= 0 && this.isLocalInstanceAuthoritative()) {
            int power = this.pendingJumpPower;
            this.pendingJumpPower = -1;
            if (this.onGround()) {
                double strength = Mth.lerp(Math.min(power, 100) / 100.0D, MIN_JUMP, MAX_JUMP);
                performJump(player, strength);
            } else if (!this.doubleJumpUsed) {
                this.doubleJumpUsed = true;
                performJump(player, DOUBLE_JUMP);
                this.resetFallDistance();
                spawnDoubleJumpParticles();
            }
        }
    }

    private void performJump(Player player, double strength) {
        Vec3 motion = this.getDeltaMovement();
        double boostX = 0.0D;
        double boostZ = 0.0D;
        if (player.zza > 0.0F) {
            float yawRad = this.getYRot() * Mth.DEG_TO_RAD;
            boostX = -Mth.sin(yawRad) * JUMP_FORWARD_BOOST;
            boostZ = Mth.cos(yawRad) * JUMP_FORWARD_BOOST;
        }
        this.setDeltaMovement(motion.x + boostX, strength, motion.z + boostZ);
        this.needsSync = true;
        this.playSound(SoundEvents.FOX_SNIFF, 0.8F, 0.6F);
    }

    private void spawnDoubleJumpParticles() {
        for (int i = 0; i < 16; i++) {
            double angle = (Math.PI * 2.0D / 16.0D) * i;
            this.level().addParticle(ParticleTypes.SOUL_FIRE_FLAME,
                    this.getX() + Math.cos(angle) * 0.8D,
                    this.getY() + 0.2D,
                    this.getZ() + Math.sin(angle) * 0.8D,
                    Math.cos(angle) * 0.05D, -0.05D, Math.sin(angle) * 0.05D);
        }
    }

    @Override
    protected Vec3 getRiddenInput(Player player, Vec3 travelVector) {
        float strafe = player.xxa * STRAFE_FACTOR;
        float forward = player.zza;
        if (forward <= 0.0F) {
            forward *= BACKWARD_FACTOR;
        }
        return new Vec3(strafe, 0.0D, forward);
    }

    @Override
    protected float getRiddenSpeed(Player player) {
        double speed = this.getAttributeValue(Attributes.MOVEMENT_SPEED);
        if (player.isSprinting()) {
            speed *= SPRINT_MULTIPLIER;
        }
        return (float) speed;
    }

    @Override
    public boolean canSprint() {
        return true;
    }

    @Override
    public void onPlayerJump(int jumpPower) {
        this.pendingJumpPower = Math.max(jumpPower, 0);
    }

    @Override
    public boolean canJump() {
        return this.isVehicle() && (this.onGround() || !this.doubleJumpUsed);
    }

    @Override
    public void handleStartJump(int jumpPower) {
    }

    @Override
    public void handleStopJump() {
    }

    @Override
    public boolean causeFallDamage(double fallDistance, float multiplier, DamageSource source) {
        for (Entity passenger : this.getIndirectPassengers()) {
            passenger.resetFallDistance();
        }
        double reduced = fallDistance - SAFE_FALL_DISTANCE;
        if (reduced <= 0.0D) {
            return false;
        }
        return super.causeFallDamage(reduced, multiplier, source);
    }

    @Override
    protected Vec3 getPassengerAttachmentPoint(Entity entity, EntityDimensions dimensions, float scale) {
        return new Vec3(0.0D, RIDER_HEIGHT * scale, RIDER_FORWARD_OFFSET * scale)
                .yRot(-this.getYRot() * Mth.DEG_TO_RAD);
    }

    @Override
    public boolean doHurtTarget(ServerLevel level, @NotNull Entity target) {
        this.playSound(SoundEvents.FOX_BITE, 1.0F, 0.4F);
        return super.doHurtTarget(level, target);
    }

    @Override
    public boolean swing(InteractionHand hand, SwingAnimation animation, boolean sendToSwingingEntity) {
        return super.swing(hand, new SwingAnimation(animation.type(), 18), sendToSwingingEntity);
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.FOX_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(@NotNull DamageSource source) {
        return SoundEvents.FOX_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.FOX_DEATH;
    }

    @Override
    protected float getSoundVolume() {
        return 0.5F;
    }

    @Override
    public float getVoicePitch() {
        return 0.5F;
    }
}
