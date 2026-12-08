package net.veroxuniverse.samurai_dynasty.entity.boss;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public final class BossTerrainHelper {

    private BossTerrainHelper() {
    }

    public static double findGroundY(Level level, double x, double startY, double z, int maxDepth) {
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos(Mth.floor(x), Mth.floor(startY), Mth.floor(z));
        for (int i = 0; i <= maxDepth; i++) {
            if (pos.getY() < level.getMinBuildHeight()) {
                return Double.NaN;
            }
            BlockState state = level.getBlockState(pos);
            if (!state.getCollisionShape(level, pos).isEmpty()) {
                return pos.getY() + 1.0D;
            }
            pos.move(Direction.DOWN);
        }
        return Double.NaN;
    }
}
