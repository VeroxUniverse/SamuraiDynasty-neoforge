package net.veroxuniverse.samurai_dynasty.entity.custom;

import mod.azure.azurelib.util.MoveAnalysis;
import net.minecraft.util.Util;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.golem.IronGolem;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.item.component.SwingAnimation;
import net.veroxuniverse.samurai_dynasty.curios.MaskCurioItem;
import net.veroxuniverse.samurai_dynasty.curios.MaskKind;
import net.veroxuniverse.samurai_dynasty.client.entities.KitsuneDispatcher;
import net.neoforged.neoforge.event.EventHooks;
import net.veroxuniverse.samurai_dynasty.entity.ModEntityTypes;
import net.veroxuniverse.samurai_dynasty.entity.goals.AnimatedMeleeAttackGoal;
import net.veroxuniverse.samurai_dynasty.entity.goals.SpawnMobNearPlayerGoal;
import net.veroxuniverse.samurai_dynasty.entity.variant.KitsuneVariant;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import static net.minecraft.world.entity.monster.hoglin.HoglinBase.throwTarget;
public class KitsuneEntity extends Monster {

    public static final int TAME_CHANCE = 10;

    public final KitsuneDispatcher dispatcher;

    public final MoveAnalysis moveAnalysis;

    private static final EntityDataAccessor<Integer> DATA_ID_TYPE_VARIANT =
            SynchedEntityData.defineId(KitsuneEntity.class, EntityDataSerializers.INT);

    public KitsuneEntity(EntityType<? extends Monster> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
        this.setPathfindingMalus(PathType.POWDER_SNOW, -1.0F);
        this.setPathfindingMalus(PathType.ON_TOP_OF_POWDER_SNOW, -1.0F);
        this.dispatcher = new KitsuneDispatcher(this);
        this.moveAnalysis = new MoveAnalysis(this);
    }

    public static AttributeSupplier setAttributes() {return Monster.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 60.0D)
                .add(Attributes.ATTACK_DAMAGE, 8.0f)
                .add(Attributes.ATTACK_SPEED, 0.3f)
                .add(Attributes.FOLLOW_RANGE, 25.0f)
                .add(Attributes.MOVEMENT_SPEED, 0.3F).build();
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new FloatGoal(this));
        this.goalSelector.addGoal(2, new AnimatedMeleeAttackGoal<>(this, 1.2D, false, (entity, target) -> entity.dispatcher.attack()));
        this.goalSelector.addGoal(3, new MoveTowardsTargetGoal(this, 1.2D, 25.0F));
        this.goalSelector.addGoal(4, new SpawnMobNearPlayerGoal<>(this, 10, 3));
        this.goalSelector.addGoal(5, new LeapAtTargetGoal(this, 0.4F));
        this.goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 6.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, 10, true, false,
                (target, level) -> !wearsKitsuneMask(target)));
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, IronGolem.class, true));
    }

    @Override
    public void tick() {
        super.tick();
        moveAnalysis.update();

        if (this.level().isClientSide()) {
            var isMovingOnGround = moveAnalysis.isMovingHorizontally() && onGround();
            Runnable animationRunner;
            if (isMovingOnGround) {
                animationRunner = dispatcher::walk;
            } else {
                animationRunner = dispatcher::idle;
            }
            animationRunner.run();
        }
    }

    @Override
    protected void customServerAiStep(ServerLevel level) {
        super.customServerAiStep(level);
        LivingEntity target = this.getTarget();
        if (target instanceof Player player && wearsKitsuneMask(player) && this.getLastHurtByMob() != player) {
            this.setTarget(null);
        }
    }

    public static boolean wearsKitsuneMask(LivingEntity entity) {
        return MaskCurioItem.isWearing(entity, MaskKind.KITSUNE);
    }

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!stack.is(Items.COOKED_CHICKEN) || !wearsKitsuneMask(player) || this.getTarget() == player) {
            return super.mobInteract(player, hand);
        }

        if (this.level() instanceof ServerLevel serverLevel) {
            if (!player.getAbilities().instabuild) {
                stack.shrink(1);
            }
            this.playSound(SoundEvents.FOX_EAT, 1.0F, 0.6F);

            if (this.random.nextInt(TAME_CHANCE) == 0) {
                KitsuneVariant variant = this.getVariant();
                TamedKitsuneEntity tamed = this.convertTo(ModEntityTypes.TAMED_KITSUNE.get(), ConversionParams.single(this, false, false), kitsune -> {});
                if (tamed != null && !EventHooks.onAnimalTame(tamed, player)) {
                    tamed.setVariant(variant);
                    tamed.tame(player);
                    tamed.setPersistenceRequired();
                    serverLevel.sendParticles(ParticleTypes.HEART, tamed.getX(), tamed.getY() + 1.2D, tamed.getZ(),
                            7, 0.5D, 0.4D, 0.5D, 0.02D);
                    serverLevel.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, tamed.getX(), tamed.getY() + 0.6D, tamed.getZ(),
                            24, 0.6D, 0.5D, 0.6D, 0.03D);
                }
            } else {
                serverLevel.sendParticles(ParticleTypes.SMOKE, this.getX(), this.getY() + 1.2D, this.getZ(),
                        7, 0.4D, 0.3D, 0.4D, 0.02D);
            }
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_ID_TYPE_VARIANT, 0);
    }

    public KitsuneVariant getVariant() {
        return KitsuneVariant.byId(this.getTypeVariant() & 255);
    }

    private int getTypeVariant() {
        return this.entityData.get(DATA_ID_TYPE_VARIANT);
    }

    private void setVariant(KitsuneVariant variant) {
        this.entityData.set(DATA_ID_TYPE_VARIANT, variant.getId() & 255);
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor pLevel, DifficultyInstance pDifficulty, EntitySpawnReason pReason, @Nullable SpawnGroupData pSpawnData) {
        KitsuneVariant variant = Util.getRandom(KitsuneVariant.values(), this.random);
        this.setVariant(variant);
        return super.finalizeSpawn(pLevel, pDifficulty, pReason, pSpawnData);
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        super.readAdditionalSaveData(input);
        this.entityData.set(DATA_ID_TYPE_VARIANT, input.getIntOr("Variant", 0));
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);
        output.putInt("Variant", this.getTypeVariant());
    }

    @Override
    public boolean swing(InteractionHand hand, SwingAnimation animation, boolean sendToSwingingEntity) {
        return super.swing(hand, new SwingAnimation(animation.type(), 18), sendToSwingingEntity);
    }

    static boolean hurtAndThrowTarget(ServerLevel serverlevel, LivingEntity pKitsune, LivingEntity pTarget) {
        float f1 = (float)pKitsune.getAttributeValue(Attributes.ATTACK_DAMAGE);
        float f;
        if ((int)f1 > 0) {
            f = f1 / 2.0F + (float)pKitsune.getRandom().nextInt((int)f1);
        } else {
            f = f1;
        }

        DamageSource damagesource = pKitsune.damageSources().mobAttack(pKitsune);
        boolean flag = pTarget.hurtServer(serverlevel, pTarget.damageSources().mobAttack(pKitsune), f);
        if (flag) {
            EnchantmentHelper.doPostAttackEffects(serverlevel, pTarget, damagesource);
            throwTarget(pKitsune, pTarget);
        }

        return flag;
    }

    @Override
    public boolean doHurtTarget(ServerLevel level, @NotNull Entity pEntity) {
        if (!(pEntity instanceof LivingEntity)) {
            return false;
        } else {
            this.playSound(SoundEvents.FOX_BITE, 1.0F, 0.4F);
            return hurtAndThrowTarget(level, this, (LivingEntity)pEntity);
        }
    }

    public int getMaxSpawnClusterSize() {
        return 2;
    }

    protected SoundEvent getAmbientSound() {
        return SoundEvents.FOX_AMBIENT;
    }

    protected SoundEvent getHurtSound(@NotNull DamageSource damageSourceIn) {
        return SoundEvents.FOX_HURT;
    }

    protected SoundEvent getDeathSound() {
        return SoundEvents.FOX_DEATH;
    }

    protected float getSoundVolume() {
        return 0.5F;
    }

    public float getVoicePitch() {
        return 0.5F;
    }

}
