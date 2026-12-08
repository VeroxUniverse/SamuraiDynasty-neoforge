package net.veroxuniverse.samurai_dynasty.worldgen.features;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.veroxuniverse.samurai_dynasty.utils.ModTags;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class KoiPondFeature extends Feature<KoiPondConfiguration> {

    private static final int CLEAR_HEIGHT = 3;
    private static final int MIN_WATER_CELLS = 6;
    private static final float SEAGRASS_CHANCE = 0.2F;
    private static final float SHORE_PATCH_THRESHOLD = 0.55F;
    private static final float SECOND_ROCK_CHANCE = 0.45F;

    public KoiPondFeature(Codec<KoiPondConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<KoiPondConfiguration> context) {
        WorldGenLevel level = context.level();
        RandomSource random = context.random();
        KoiPondConfiguration config = context.config();
        BlockPos origin = context.origin();

        int surfaceY = origin.getY() - 1;
        int minRadius = Math.min(config.minRadius(), config.maxRadius());
        float baseRadius = Mth.nextInt(random, minRadius, config.maxRadius()) + random.nextFloat() * 0.5F;
        float phaseA = random.nextFloat() * Mth.TWO_PI;
        float phaseB = random.nextFloat() * Mth.TWO_PI;
        float phaseC = random.nextFloat() * Mth.TWO_PI;
        float shorePhase = random.nextFloat() * Mth.TWO_PI;
        int bound = Mth.ceil(baseRadius * 1.45F) + 1;

        if (!isValidArea(level, origin, surfaceY, bound + 1)) {
            return false;
        }

        Map<BlockPos, Integer> waterCells = new HashMap<>();
        for (int dx = -bound; dx <= bound; dx++) {
            for (int dz = -bound; dz <= bound; dz++) {
                float angle = (float) Mth.atan2(dz, dx);
                float edge = edgeRadius(baseRadius, angle, phaseA, phaseB, phaseC);
                float distance = Mth.sqrt(dx * dx + dz * dz);
                if (distance <= edge) {
                    int depth;
                    if (distance < edge * 0.35F && baseRadius >= 4.0F) {
                        depth = 3;
                    } else if (distance < edge * 0.7F) {
                        depth = 2;
                    } else {
                        depth = 1;
                    }
                    waterCells.put(new BlockPos(origin.getX() + dx, surfaceY, origin.getZ() + dz), depth);
                }
            }
        }

        if (waterCells.size() < MIN_WATER_CELLS) {
            return false;
        }

        Set<BlockPos> shoreCells = new LinkedHashSet<>();
        for (BlockPos cell : waterCells.keySet()) {
            for (int ox = -1; ox <= 1; ox++) {
                for (int oz = -1; oz <= 1; oz++) {
                    BlockPos neighbor = cell.offset(ox, 0, oz);
                    if (!waterCells.containsKey(neighbor)) {
                        shoreCells.add(neighbor);
                    }
                }
            }
        }

        for (BlockPos shore : shoreCells) {
            secureShore(level, shore);
            float angle = (float) Mth.atan2(shore.getZ() - origin.getZ(), shore.getX() - origin.getX());
            float patch = 0.5F + 0.5F * Mth.sin(angle * 2.0F + shorePhase);
            if (patch > SHORE_PATCH_THRESHOLD && touchesWater(waterCells, shore) && random.nextFloat() < config.shoreChance()) {
                clearAbove(level, shore);
                level.setBlock(shore, config.shore().getState(random, shore), 2);
            }
        }

        for (Map.Entry<BlockPos, Integer> entry : waterCells.entrySet()) {
            BlockPos cell = entry.getKey();
            int depth = entry.getValue();
            clearAbove(level, cell);
            for (int i = 0; i < depth; i++) {
                level.setBlock(cell.below(i), Blocks.WATER.defaultBlockState(), 2);
            }
            BlockPos bottomPos = cell.below(depth);
            level.setBlock(bottomPos, config.bottom().getState(random, bottomPos), 2);
            if (depth >= 2 && random.nextFloat() < SEAGRASS_CHANCE) {
                level.setBlock(bottomPos.above(), Blocks.SEAGRASS.defaultBlockState(), 2);
            }
        }

        for (BlockPos cell : waterCells.keySet()) {
            if (random.nextFloat() < config.lilyPadChance()) {
                BlockPos padPos = cell.above();
                BlockState pad = Blocks.LILY_PAD.defaultBlockState();
                if (level.isEmptyBlock(padPos) && pad.canSurvive(level, padPos)) {
                    level.setBlock(padPos, pad, 2);
                }
            }
        }

        List<BlockPos> shoreList = new ArrayList<>(shoreCells);
        int rocks = config.maxRocks() > 0 ? random.nextInt(config.maxRocks() + 1) : 0;
        for (int i = 0; i < rocks && !shoreList.isEmpty(); i++) {
            BlockPos shore = shoreList.remove(random.nextInt(shoreList.size()));
            placeRock(level, random, config, shore.above());
        }

        for (BlockPos shore : shoreList) {
            if (random.nextFloat() < config.reedChance()) {
                placeReed(level, random, shore.above());
            }
        }

        return true;
    }

    private static boolean touchesWater(Map<BlockPos, Integer> waterCells, BlockPos pos) {
        for (Direction direction : Direction.Plane.HORIZONTAL) {
            if (waterCells.containsKey(pos.relative(direction))) {
                return true;
            }
        }
        return false;
    }

    private static float edgeRadius(float base, float angle, float phaseA, float phaseB, float phaseC) {
        float wobble = 1.0F
                + 0.22F * Mth.sin(angle * 2.0F + phaseA)
                + 0.14F * Mth.sin(angle * 3.0F + phaseB)
                + 0.08F * Mth.sin(angle * 5.0F + phaseC);
        return base * wobble;
    }

    private boolean isValidArea(WorldGenLevel level, BlockPos origin, int surfaceY, int bound) {
        for (int dx = -bound; dx <= bound; dx++) {
            for (int dz = -bound; dz <= bound; dz++) {
                int x = origin.getX() + dx;
                int z = origin.getZ() + dz;
                int groundY = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, x, z) - 1;
                if (Math.abs(groundY - surfaceY) > 1) {
                    return false;
                }
                BlockState ground = level.getBlockState(new BlockPos(x, groundY, z));
                if (!ground.is(ModTags.SPIRIT_VALID_GROUND) && !ground.is(BlockTags.DIRT)) {
                    return false;
                }
            }
        }
        return true;
    }

    private void secureShore(WorldGenLevel level, BlockPos shore) {
        BlockState current = level.getBlockState(shore);
        if (current.isSolid()) {
            return;
        }
        if (!level.getBlockState(shore.below()).isSolid()) {
            level.setBlock(shore.below(), Blocks.DIRT.defaultBlockState(), 2);
        }
        clearAbove(level, shore.below());
        level.setBlock(shore, Blocks.GRASS_BLOCK.defaultBlockState(), 2);
    }

    private void clearAbove(WorldGenLevel level, BlockPos pos) {
        for (int i = 1; i <= CLEAR_HEIGHT; i++) {
            BlockPos above = pos.above(i);
            BlockState state = level.getBlockState(above);
            if (state.isAir() || state.is(BlockTags.LOGS)) {
                continue;
            }
            level.setBlock(above, Blocks.AIR.defaultBlockState(), 2);
        }
    }

    private void placeRock(WorldGenLevel level, RandomSource random, KoiPondConfiguration config, BlockPos pos) {
        if (!level.getBlockState(pos.below()).isSolid() || !level.getBlockState(pos).canBeReplaced()) {
            return;
        }
        level.setBlock(pos, config.rock().getState(random, pos), 2);
        if (random.nextFloat() < SECOND_ROCK_CHANCE) {
            Direction direction = Direction.Plane.HORIZONTAL.getRandomDirection(random);
            BlockPos side = pos.relative(direction);
            if (level.getBlockState(side.below()).isSolid() && level.getBlockState(side).canBeReplaced()) {
                level.setBlock(side, config.rock().getState(random, side), 2);
            }
        }
    }

    private void placeReed(WorldGenLevel level, RandomSource random, BlockPos pos) {
        BlockState cane = Blocks.SUGAR_CANE.defaultBlockState();
        if (!level.isEmptyBlock(pos) || !cane.canSurvive(level, pos)) {
            return;
        }
        int height = 1 + random.nextInt(2);
        for (int i = 0; i < height; i++) {
            BlockPos canePos = pos.above(i);
            if (!level.isEmptyBlock(canePos)) {
                return;
            }
            level.setBlock(canePos, cane, 2);
        }
    }
}
