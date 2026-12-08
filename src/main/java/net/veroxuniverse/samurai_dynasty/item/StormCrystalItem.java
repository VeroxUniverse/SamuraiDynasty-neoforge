package net.veroxuniverse.samurai_dynasty.item;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.AABB;
import net.veroxuniverse.samurai_dynasty.entity.ModEntityTypes;
import net.veroxuniverse.samurai_dynasty.entity.custom.StormCrystalEntity;
import org.jetbrains.annotations.NotNull;

public class StormCrystalItem extends Item {

    public StormCrystalItem(Properties properties) {
        super(properties);
    }

    @Override
    public @NotNull InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos above = context.getClickedPos().above();
        if (!level.isEmptyBlock(above) || !level.isEmptyBlock(above.above())) {
            return InteractionResult.FAIL;
        }
        double x = above.getX();
        double y = above.getY();
        double z = above.getZ();
        if (!level.getEntities((Entity) null, new AABB(x, y, z, x + 1.0D, y + 2.0D, z + 1.0D)).isEmpty()) {
            return InteractionResult.FAIL;
        }
        if (level instanceof ServerLevel serverLevel) {
            StormCrystalEntity crystal = ModEntityTypes.STORM_CRYSTAL.get().create(serverLevel, EntitySpawnReason.SPAWN_ITEM_USE);
            if (crystal == null) {
                return InteractionResult.FAIL;
            }
            crystal.snapTo(x + 0.5D, y, z + 0.5D, 0.0F, 0.0F);
            serverLevel.addFreshEntity(crystal);
            serverLevel.gameEvent(context.getPlayer(), GameEvent.ENTITY_PLACE, above);
        }
        context.getItemInHand().shrink(1);
        return InteractionResult.SUCCESS;
    }

    @Override
    public boolean isFoil(@NotNull ItemStack stack) {
        return true;
    }
}
