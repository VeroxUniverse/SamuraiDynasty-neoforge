package net.veroxuniverse.samurai_dynasty.entity.custom;

import mod.azure.azurelib.util.MoveAnalysis;
import net.minecraft.core.BlockPos;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RangedBowAttackGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomFlyingGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.golem.IronGolem;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.entity.npc.villager.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.SwingAnimation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;
import net.veroxuniverse.samurai_dynasty.client.entities.TenguDispatcher;
import net.veroxuniverse.samurai_dynasty.entity.goals.AnimatedMeleeAttackGoal;
import net.veroxuniverse.samurai_dynasty.registry.ItemsRegistry;
import org.jetbrains.annotations.Nullable;

public class TenguEntity extends Monster implements RangedAttackMob {

    private static final EntityDataAccessor<Boolean> DATA_FLYING =
            SynchedEntityData.defineId(TenguEntity.class, EntityDataSerializers.BOOLEAN);

    private static final int MIN_FLIGHT_TICKS = 60;
    private static final int TAKEOFF_COOLDOWN = 60;
    private static final double TAKEOFF_HEIGHT = 3.0D;
    private static final float IDLE_FLIGHT_CHANCE = 1.0F / 600.0F;

    public final TenguDispatcher dispatcher;
    public final MoveAnalysis moveAnalysis;

    private final PathNavigation groundNavigation;
    private final PathNavigation flyingNavigation;
    private final MoveControl groundMoveControl;
    private final MoveControl flyingMoveControl;

    private final RangedBowAttackGoal<TenguEntity> bowGoal = new RangedBowAttackGoal<>(this, 1.0D, 20, 15.0F);
    private final AnimatedMeleeAttackGoal<TenguEntity> meleeGoal = new AnimatedMeleeAttackGoal<>(this, 1.2D, true,
            (entity, target) -> entity.dispatcher.attack());

    private int flightTicks;
    private int idleFlightTicks;
    private int takeoffCooldown;

    public TenguEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.dispatcher = new TenguDispatcher(this);
        this.moveAnalysis = new MoveAnalysis(this);

        this.groundNavigation = this.navigation;
        FlyingPathNavigation flying = new FlyingPathNavigation(this, level);
        flying.setCanOpenDoors(false);
        flying.setCanFloat(true);
        flying.getNodeEvaluator().setCanPassDoors(true);
        this.flyingNavigation = flying;

        this.groundMoveControl = this.moveControl;
        this.flyingMoveControl = new FlyingMoveControl(this, 20, true);
        this.setDropChance(EquipmentSlot.MAINHAND, 0.05F);
        this.reassessWeaponGoal();
    }

    public static AttributeSupplier setAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 40.0D)
                .add(Attributes.ATTACK_DAMAGE, 4.0D)
                .add(Attributes.ATTACK_SPEED, 1.6D)
                .add(Attributes.ARMOR, 4.0D)
                .add(Attributes.FOLLOW_RANGE, 32.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.25D)
                .add(Attributes.FLYING_SPEED, 0.35D)
                .build();
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        return new GroundPathNavigation(this, level);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new FloatGoal(this));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 1.0D) {
            @Override
            public boolean canUse() {
                return !TenguEntity.this.isFlying() && super.canUse();
            }

            @Override
            public boolean canContinueToUse() {
                return !TenguEntity.this.isFlying() && super.canContinueToUse();
            }
        });
        this.goalSelector.addGoal(5, new WaterAvoidingRandomFlyingGoal(this, 1.0D) {
            @Override
            public boolean canUse() {
                return TenguEntity.this.isFlying() && super.canUse();
            }

            @Override
            public boolean canContinueToUse() {
                return TenguEntity.this.isFlying() && super.canContinueToUse();
            }
        });
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, AbstractVillager.class, false));
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, IronGolem.class, true));
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_FLYING, false);
    }

    public boolean isFlying() {
        return this.entityData.get(DATA_FLYING);
    }

    private void setFlying(boolean flying) {
        if (flying == this.isFlying()) {
            return;
        }
        this.navigation.stop();
        this.entityData.set(DATA_FLYING, flying);
        this.navigation = flying ? this.flyingNavigation : this.groundNavigation;
        this.moveControl = flying ? this.flyingMoveControl : this.groundMoveControl;
        this.setNoGravity(flying);
        this.flightTicks = 0;
    }

    private void takeOff() {
        this.setFlying(true);
        Vec3 motion = this.getDeltaMovement();
        this.setDeltaMovement(motion.x, Math.max(motion.y, 0.35D), motion.z);
        this.needsSync = true;
    }

    private void land() {
        this.setFlying(false);
        this.idleFlightTicks = 0;
        this.takeoffCooldown = TAKEOFF_COOLDOWN;
    }

    private void updateFlightMode() {
        if (this.takeoffCooldown > 0) {
            this.takeoffCooldown--;
        }
        LivingEntity target = this.getTarget();

        if (!this.isFlying()) {
            if ((this.fallDistance > 3.0F && this.takeoffCooldown <= 0) || this.isInWater()) {
                this.takeOff();
                return;
            }
            if (target != null && target.isAlive()) {
                double dy = target.getY() - this.getY();
                if (dy > TAKEOFF_HEIGHT) {
                    this.takeOff();
                } else if (this.takeoffCooldown <= 0 && this.tickCount % 20 == 0 && !this.canWalkTo(target)) {
                    this.takeOff();
                }
            } else if (this.onGround() && this.random.nextFloat() < IDLE_FLIGHT_CHANCE) {
                this.idleFlightTicks = 100 + this.random.nextInt(120);
                this.takeOff();
            }
            return;
        }

        this.flightTicks++;
        if (this.flightTicks < MIN_FLIGHT_TICKS || this.isInWater()) {
            return;
        }
        boolean groundBelow = this.hasGroundBelow(4);
        if (target != null && target.isAlive()) {
            double dy = target.getY() - this.getY();
            if (groundBelow && target.onGround() && Math.abs(dy) < 2.0D
                    && this.tickCount % 10 == 0 && this.canWalkTo(target)) {
                this.land();
            }
        } else if (this.idleFlightTicks <= 0 || this.flightTicks > this.idleFlightTicks) {
            if (groundBelow) {
                this.land();
            } else if (this.tickCount % 20 == 0) {
                int groundY = this.level().getHeight(Heightmap.Types.MOTION_BLOCKING, this.getBlockX(), this.getBlockZ());
                this.navigation.moveTo(this.getX(), groundY + 1.0D, this.getZ(), 1.0D);
            }
        }
    }

    private boolean canWalkTo(LivingEntity target) {
        Path path = this.groundNavigation.createPath(target, 0);
        return path != null && path.canReach();
    }

    private boolean hasGroundBelow(int maxDistance) {
        BlockPos.MutableBlockPos pos = this.blockPosition().mutable();
        for (int i = 0; i <= maxDistance; i++) {
            pos.move(0, -1, 0);
            BlockState state = this.level().getBlockState(pos);
            if (!state.getCollisionShape(this.level(), pos).isEmpty()) {
                return state.getFluidState().isEmpty();
            }
            if (!state.getFluidState().isEmpty()) {
                return false;
            }
        }
        return false;
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (!this.level().isClientSide()) {
            this.updateFlightMode();
        }
    }

    @Override
    public void tick() {
        super.tick();
        moveAnalysis.update();

        if (this.level().isClientSide()) {
            if (this.isUsingItem() && this.isHoldingBow()) {
                dispatcher.aim();
            } else {
                dispatcher.armsIdle();
            }
            if (this.isFlying()) {
                dispatcher.fly();
                if (this.tickCount % 16 == 0 && !this.isSilent()) {
                    this.level().playLocalSound(this.getX(), this.getY(), this.getZ(), SoundEvents.PHANTOM_FLAP,
                            this.getSoundSource(), 0.35F, 1.1F + this.random.nextFloat() * 0.2F, false);
                }
            } else if (moveAnalysis.isMovingHorizontally() && this.onGround()) {
                dispatcher.walk();
            } else {
                dispatcher.idle();
            }
        }
    }

    @Override
    public boolean causeFallDamage(double fallDistance, float multiplier, DamageSource source) {
        return false;
    }

    @Override
    @Nullable
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty,
                                        EntitySpawnReason spawnType, @Nullable SpawnGroupData spawnGroupData) {
        spawnGroupData = super.finalizeSpawn(level, difficulty, spawnType, spawnGroupData);
        RandomSource random = level.getRandom();
        this.populateDefaultEquipmentSlots(random, difficulty);
        this.populateDefaultEquipmentEnchantments(level, random, difficulty);
        this.setCanPickUpLoot(true);
        return spawnGroupData;
    }

    @Override
    protected void populateDefaultEquipmentSlots(RandomSource random, DifficultyInstance difficulty) {
        float roll = random.nextFloat();
        Item weapon;
        if (roll < 0.30F) {
            weapon = ItemsRegistry.KATANA.get();
        } else if (roll < 0.48F) {
            weapon = ItemsRegistry.WAKIZASHI.get();
        } else if (roll < 0.58F) {
            weapon = ItemsRegistry.NAGINATA.get();
        } else if (roll < 0.66F) {
            weapon = ItemsRegistry.ODACHI.get();
        } else if (roll < 0.75F) {
            weapon = ItemsRegistry.NAGAMAKI.get();
        } else {
            weapon = ItemsRegistry.YUMI.get();
        }
        this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(weapon));
    }

    @Override
    public boolean swing(InteractionHand hand, SwingAnimation animation, boolean sendToSwingingEntity) {
        return super.swing(hand, new SwingAnimation(animation.type(), 10), sendToSwingingEntity);
    }

    public boolean isHoldingBow() {
        return this.getMainHandItem().getItem() instanceof BowItem;
    }

    public void reassessWeaponGoal() {
        if (this.level() == null || this.level().isClientSide() || this.bowGoal == null) {
            return;
        }
        this.goalSelector.removeGoal(this.meleeGoal);
        this.goalSelector.removeGoal(this.bowGoal);
        if (this.isHoldingBow()) {
            this.goalSelector.addGoal(2, this.bowGoal);
        } else {
            this.goalSelector.addGoal(2, this.meleeGoal);
        }
    }

    @Override
    public void setItemSlot(EquipmentSlot slot, ItemStack stack) {
        super.setItemSlot(slot, stack);
        if (slot == EquipmentSlot.MAINHAND) {
            this.reassessWeaponGoal();
        }
    }

    @Override
    public boolean canUseNonMeleeWeapon(ItemStack item) {
        return item.getItem() instanceof BowItem;
    }

    @Override
    public void performRangedAttack(LivingEntity target, float velocity) {
        ItemStack weapon = this.getItemInHand(ProjectileUtil.getWeaponHoldingHand(this, item -> item instanceof BowItem));
        ItemStack ammo = this.getProjectile(weapon);
        AbstractArrow arrow = ProjectileUtil.getMobArrow(this, ammo, velocity, weapon);
        double dx = target.getX() - this.getX();
        double dy = target.getY(0.3333333333333333D) - arrow.getY();
        double dz = target.getZ() - this.getZ();
        double horizontal = Math.sqrt(dx * dx + dz * dz);
        arrow.shoot(dx, dy + horizontal * 0.2D, dz, 1.9F, (float) (14 - this.level().getDifficulty().getId() * 4));
        this.playSound(SoundEvents.SKELETON_SHOOT, 1.0F, 1.0F / (this.getRandom().nextFloat() * 0.4F + 0.8F));
        this.level().addFreshEntity(arrow);
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Flying", this.isFlying());
    }

    @Override
    protected void readAdditionalSaveData(ValueInput tag) {
        super.readAdditionalSaveData(tag);
        this.setFlying(tag.getBooleanOr("Flying", false));
        this.reassessWeaponGoal();
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        this.playSound(SoundEvents.ZOMBIE_STEP, 0.15F, 1.2F);
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.VINDICATOR_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.VINDICATOR_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.VINDICATOR_DEATH;
    }

    @Override
    public float getVoicePitch() {
        return super.getVoicePitch() * 0.85F;
    }
}
