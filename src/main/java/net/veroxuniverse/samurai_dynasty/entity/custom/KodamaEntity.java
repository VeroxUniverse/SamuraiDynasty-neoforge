package net.veroxuniverse.samurai_dynasty.entity.custom;

import mod.azure.azurelib.common.util.MoveAnalysis;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.veroxuniverse.samurai_dynasty.client.entities.KodamaDispatcher;
import org.jetbrains.annotations.NotNull;

public class KodamaEntity extends PathfinderMob {

    public final KodamaDispatcher dispatcher;
    public final MoveAnalysis moveAnalysis;

    private int rattleCooldown;

    public KodamaEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        this.dispatcher = new KodamaDispatcher(this);
        this.moveAnalysis = new MoveAnalysis(this);
        this.xpReward = 1;
    }

    public static AttributeSupplier setAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 6.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.22D)
                .add(Attributes.FOLLOW_RANGE, 16.0D)
                .build();
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new PanicGoal(this, 1.6D));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.8D));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 6.0F));
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));
    }

    @Override
    public void tick() {
        super.tick();
        moveAnalysis.update();

        if (this.level().isClientSide) {
            if (moveAnalysis.isMovingHorizontally() && this.onGround()) {
                dispatcher.walk();
            } else {
                dispatcher.idle();
            }
            if (this.random.nextInt(12) == 0) {
                this.level().addParticle(ParticleTypes.HAPPY_VILLAGER, this.getRandomX(0.3D), this.getY() + 0.6D + this.random.nextDouble() * 0.4D, this.getRandomZ(0.3D), 0.0D, 0.01D, 0.0D);
            }
        } else {
            if (this.rattleCooldown > 0) {
                this.rattleCooldown--;
            } else if (this.random.nextInt(400) == 0) {
                this.rattleCooldown = 200;
                this.dispatcher.rattle();
                this.playSound(SoundEvents.BAMBOO_WOOD_HIT, 0.4F, 1.6F + this.random.nextFloat() * 0.3F);
            }
        }
    }

    @Override
    protected void playStepSound(@NotNull BlockPos pos, @NotNull BlockState state) {
        this.playSound(SoundEvents.AZALEA_LEAVES_STEP, 0.1F, 1.6F);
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
        return 0.15F;
    }

    @Override
    public float getVoicePitch() {
        return super.getVoicePitch() * 1.4F;
    }

    @Override
    public boolean removeWhenFarAway(double distance) {
        return false;
    }
}
