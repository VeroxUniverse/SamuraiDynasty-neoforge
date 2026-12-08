package net.veroxuniverse.samurai_dynasty.entity.custom;

import net.minecraft.util.Util;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.fox.Fox;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.veroxuniverse.samurai_dynasty.entity.ModEntityTypes;
import net.veroxuniverse.samurai_dynasty.entity.variant.TwoTailedVariant;
import org.jetbrains.annotations.Nullable;

public class TwoTailedFox extends Fox {

    private static final EntityDataAccessor<Integer> DATA_TWO_TAILED_VARIANT =
            SynchedEntityData.defineId(TwoTailedFox.class, EntityDataSerializers.INT);

    public TwoTailedFox(EntityType<? extends Fox> entityType, Level level) {
        super(entityType, level);
    }

    public static AttributeSupplier setAttributes() {
        return Fox.createAttributes()
                .add(Attributes.MAX_HEALTH, 20.0D)
                .add(Attributes.FOLLOW_RANGE, 32.0D)
                .add(Attributes.ATTACK_DAMAGE, 3.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.3D)
                .build();
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_TWO_TAILED_VARIANT, 0);
    }

    public TwoTailedVariant getTwoTailedVariant() {
        return TwoTailedVariant.byId(this.entityData.get(DATA_TWO_TAILED_VARIANT) & 255);
    }

    public void setTwoTailedVariant(TwoTailedVariant variant) {
        this.entityData.set(DATA_TWO_TAILED_VARIANT, variant.getId() & 255);
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, EntitySpawnReason spawnType, @Nullable SpawnGroupData spawnGroupData) {
        this.setTwoTailedVariant(Util.getRandom(TwoTailedVariant.values(), this.random));
        return super.finalizeSpawn(level, difficulty, spawnType, spawnGroupData);
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("TwoTailedVariant", this.entityData.get(DATA_TWO_TAILED_VARIANT));
    }

    @Override
    protected void readAdditionalSaveData(ValueInput tag) {
        super.readAdditionalSaveData(tag);
        this.entityData.set(DATA_TWO_TAILED_VARIANT, tag.getIntOr("TwoTailedVariant", 0));
    }

    @Nullable
    @Override
    public Fox getBreedOffspring(ServerLevel level, AgeableMob otherParent) {
        TwoTailedFox baby = ModEntityTypes.TWOTAILED.get().create(level, EntitySpawnReason.BREEDING);
        if (baby != null) {
            TwoTailedVariant variant = this.random.nextBoolean() || !(otherParent instanceof TwoTailedFox other)
                    ? this.getTwoTailedVariant()
                    : other.getTwoTailedVariant();
            baby.setTwoTailedVariant(variant);
        }
        return baby;
    }
}
