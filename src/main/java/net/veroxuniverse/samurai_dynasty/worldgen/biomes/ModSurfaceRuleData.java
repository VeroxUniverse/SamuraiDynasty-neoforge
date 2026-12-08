package net.veroxuniverse.samurai_dynasty.worldgen.biomes;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Noises;
import net.minecraft.world.level.levelgen.SurfaceRules;

public class ModSurfaceRuleData {

    private static final SurfaceRules.RuleSource DIRT = makeStateRule(Blocks.DIRT);
    private static final SurfaceRules.RuleSource GRASS_BLOCK = makeStateRule(Blocks.GRASS_BLOCK);
    private static final SurfaceRules.RuleSource PODZOL = makeStateRule(Blocks.PODZOL);
    private static final SurfaceRules.RuleSource COARSE_DIRT = makeStateRule(Blocks.COARSE_DIRT);
    private static final SurfaceRules.RuleSource MOSS_BLOCK = makeStateRule(Blocks.MOSS_BLOCK);

    private static final double TWISTTHORN_COARSE_NOISE = 0.22D;
    private static final double TWISTTHORN_PODZOL_NOISE = 0.08D;
    private static final double SPIRIT_BLOSSOM_MOSS_NOISE = -0.22D;

    public static SurfaceRules.RuleSource makeRules() {
        SurfaceRules.ConditionSource isAtOrAboveWaterLevel = SurfaceRules.waterBlockCheck(-1, 0);
        SurfaceRules.ConditionSource abovePreSurface = SurfaceRules.abovePreliminarySurface();

        SurfaceRules.RuleSource twistthornTop = SurfaceRules.sequence(
                SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.SURFACE, TWISTTHORN_COARSE_NOISE, Double.MAX_VALUE), COARSE_DIRT),
                SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.SURFACE, TWISTTHORN_PODZOL_NOISE, Double.MAX_VALUE), PODZOL),
                GRASS_BLOCK
        );

        SurfaceRules.RuleSource spiritBlossomTop = SurfaceRules.sequence(
                SurfaceRules.ifTrue(SurfaceRules.noiseCondition(Noises.SURFACE, -Double.MAX_VALUE, SPIRIT_BLOSSOM_MOSS_NOISE), MOSS_BLOCK),
                GRASS_BLOCK
        );

        return SurfaceRules.sequence(
                SurfaceRules.ifTrue(
                        SurfaceRules.isBiome(ModBiomes.TWISTTHORN_FOREST),
                        surface(abovePreSurface, isAtOrAboveWaterLevel, twistthornTop)
                ),
                SurfaceRules.ifTrue(
                        SurfaceRules.isBiome(ModBiomes.SPIRIT_BLOSSOM_FOREST),
                        surface(abovePreSurface, isAtOrAboveWaterLevel, spiritBlossomTop)
                )
        );
    }

    private static SurfaceRules.RuleSource surface(SurfaceRules.ConditionSource abovePreSurface,
                                                   SurfaceRules.ConditionSource isAtOrAboveWaterLevel,
                                                   SurfaceRules.RuleSource top) {
        return SurfaceRules.ifTrue(
                abovePreSurface,
                SurfaceRules.ifTrue(
                        SurfaceRules.ON_FLOOR,
                        SurfaceRules.sequence(
                                SurfaceRules.ifTrue(isAtOrAboveWaterLevel, top),
                                DIRT
                        )
                )
        );
    }

    private static SurfaceRules.RuleSource makeStateRule(Block block) {
        return SurfaceRules.state(block.defaultBlockState());
    }
}
