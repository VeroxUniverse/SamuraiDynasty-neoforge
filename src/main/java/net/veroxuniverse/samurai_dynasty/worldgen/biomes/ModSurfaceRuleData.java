package net.veroxuniverse.samurai_dynasty.worldgen.biomes;

import net.minecraft.core.HolderGetter;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Noises;
import net.minecraft.world.level.levelgen.material.MaterialRules;
import net.minecraft.world.level.levelgen.material.condition.MaterialCondition;
import net.minecraft.world.level.levelgen.material.rule.MaterialRule;
import net.minecraft.world.level.levelgen.placement.CaveSurface;

public class ModSurfaceRuleData {

    private static final MaterialRule DIRT = makeStateRule(Blocks.DIRT);
    private static final MaterialRule GRASS_BLOCK = makeStateRule(Blocks.GRASS_BLOCK);
    private static final MaterialRule PODZOL = makeStateRule(Blocks.PODZOL);
    private static final MaterialRule COARSE_DIRT = makeStateRule(Blocks.COARSE_DIRT);
    private static final MaterialRule MOSS_BLOCK = makeStateRule(Blocks.MOSS_BLOCK);

    private static final double TWISTTHORN_COARSE_NOISE = 0.22D;
    private static final double TWISTTHORN_PODZOL_NOISE = 0.08D;
    private static final double SPIRIT_BLOSSOM_MOSS_NOISE = -0.22D;

    public static MaterialRule makeRules(RegistryAccess registryAccess) {
        HolderGetter<Biome> biomes = registryAccess.lookupOrThrow(Registries.BIOME);
        MaterialCondition isAtOrAboveWaterLevel = MaterialRules.waterBlockCheck(-1, 0);
        MaterialCondition abovePreSurface = MaterialRules.abovePreliminarySurface();
        MaterialCondition onFloor = MaterialRules.stoneDepthCheck(0, false, CaveSurface.FLOOR);

        MaterialRule twistthornTop = MaterialRules.sequence(
                MaterialRules.ifTrue(MaterialRules.noiseCondition2d(Noises.SURFACE, TWISTTHORN_COARSE_NOISE, Double.MAX_VALUE), COARSE_DIRT),
                MaterialRules.ifTrue(MaterialRules.noiseCondition2d(Noises.SURFACE, TWISTTHORN_PODZOL_NOISE, Double.MAX_VALUE), PODZOL),
                GRASS_BLOCK
        );

        MaterialRule spiritBlossomTop = MaterialRules.sequence(
                MaterialRules.ifTrue(MaterialRules.noiseCondition2d(Noises.SURFACE, -Double.MAX_VALUE, SPIRIT_BLOSSOM_MOSS_NOISE), MOSS_BLOCK),
                GRASS_BLOCK
        );

        return MaterialRules.sequence(
                MaterialRules.ifTrue(
                        MaterialRules.isBiome(biomes, ModBiomes.TWISTTHORN_FOREST),
                        surface(abovePreSurface, onFloor, isAtOrAboveWaterLevel, twistthornTop)
                ),
                MaterialRules.ifTrue(
                        MaterialRules.isBiome(biomes, ModBiomes.SPIRIT_BLOSSOM_FOREST),
                        surface(abovePreSurface, onFloor, isAtOrAboveWaterLevel, spiritBlossomTop)
                )
        );
    }

    private static MaterialRule surface(MaterialCondition abovePreSurface,
                                        MaterialCondition onFloor,
                                        MaterialCondition isAtOrAboveWaterLevel,
                                        MaterialRule top) {
        return MaterialRules.ifTrue(
                abovePreSurface,
                MaterialRules.ifTrue(
                        onFloor,
                        MaterialRules.sequence(
                                MaterialRules.ifTrue(isAtOrAboveWaterLevel, top),
                                DIRT
                        )
                )
        );
    }

    private static MaterialRule makeStateRule(Block block) {
        return MaterialRules.state(block.defaultBlockState());
    }
}
