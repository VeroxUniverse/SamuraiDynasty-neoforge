package net.veroxuniverse.samurai_dynasty.worldgen;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.features.MiscOverworldFeatures;
import net.minecraft.data.worldgen.features.VegetationFeatures;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.placement.BiomeFilter;
import net.minecraft.world.level.levelgen.placement.BlockPredicateFilter;
import net.minecraft.world.level.levelgen.placement.CountPlacement;
import net.minecraft.world.level.levelgen.placement.InSquarePlacement;
import net.minecraft.world.level.levelgen.placement.OffsetPlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.minecraft.world.level.levelgen.placement.RarityFilter;
import net.minecraft.world.level.levelgen.placement.SurfaceWaterDepthFilter;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.utils.ModTags;

import java.util.ArrayList;
import java.util.List;

public class ModPlacedFeatures {

    public static final ResourceKey<PlacedFeature> SPIDER_LILLY_PLACED_KEY = registerKey("spider_lilly_placed");
    public static final ResourceKey<PlacedFeature> TWISTTHORN_PETALS_PLACED_KEY = registerKey("twistthorn_petals_placed");
    public static final ResourceKey<PlacedFeature> SPIRIT_BLOSSOM_PETALS_PLACED_KEY = registerKey("spirit_blossom_petals_placed");
    public static final ResourceKey<PlacedFeature> MOSS_PLACED_KEY = registerKey("moss_placed");

    public static final ResourceKey<PlacedFeature> ANDESITE_ROCK_PLACED_KEY = registerKey("andesite_rock_placed");
    public static final ResourceKey<PlacedFeature> SPIRIT_STONE_ROCK_PLACED_KEY = registerKey("spirit_stone_rock_placed");
    public static final ResourceKey<PlacedFeature> MOSSY_ROCK_PLACED_KEY = registerKey("mossy_rock_placed");

    public static final ResourceKey<PlacedFeature> SPIRIT_FERN_PLACED_KEY = registerKey("spirit_fern_placed");
    public static final ResourceKey<PlacedFeature> SPIRIT_TAIGA_GRASS_PLACED_KEY = registerKey("spirit_taiga_grass_placed");
    public static final ResourceKey<PlacedFeature> SPIRIT_BAMBOO_PLACED_KEY = registerKey("spirit_bamboo_placed");

    public static final ResourceKey<PlacedFeature> SPIRIT_BLOSSOM_POND_PLACED_KEY = registerKey("spirit_blossom_pond_placed");
    public static final ResourceKey<PlacedFeature> TWISTTHORN_POND_PLACED_KEY = registerKey("twistthorn_pond_placed");

    public static void bootstrap(BootstrapContext<PlacedFeature> context) {
        HolderGetter<Feature> configuredFeatures = context.lookup(Registries.FEATURE);

        register(context, SPIDER_LILLY_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.SPIDER_LILLY_KEY),
                groundVegetation(5, 2));
        register(context, TWISTTHORN_PETALS_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.TWISTTHORN_PETALS_KEY),
                groundVegetation(5, 1));
        register(context, SPIRIT_BLOSSOM_PETALS_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.SPIRIT_BLOSSOM_PETALS_KEY),
                groundVegetation(4, 1));
        register(context, MOSS_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.MOSS_KEY),
                groundVegetation(7, 1));

        register(context, ANDESITE_ROCK_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.ANDESITE_ROCK_KEY),
                List.of(
                        RarityFilter.onAverageOnceEvery(3),
                        InSquarePlacement.spread(),
                        SurfaceWaterDepthFilter.forMaxDepth(0),
                        PlacementUtils.HEIGHTMAP_OCEAN_FLOOR,
                        BiomeFilter.biome()
                ));
        register(context, SPIRIT_STONE_ROCK_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.SPIRIT_STONE_ROCK_KEY),
                List.of(
                        RarityFilter.onAverageOnceEvery(5),
                        InSquarePlacement.spread(),
                        SurfaceWaterDepthFilter.forMaxDepth(0),
                        PlacementUtils.HEIGHTMAP_OCEAN_FLOOR,
                        BiomeFilter.biome()
                ));

        register(context, MOSSY_ROCK_PLACED_KEY, configuredFeatures.getOrThrow(MiscOverworldFeatures.FOREST_ROCK),
                List.of(
                        RarityFilter.onAverageOnceEvery(3),
                        InSquarePlacement.spread(),
                        SurfaceWaterDepthFilter.forMaxDepth(0),
                        PlacementUtils.HEIGHTMAP_OCEAN_FLOOR,
                        BiomeFilter.biome()
                ));

        register(context, SPIRIT_FERN_PLACED_KEY, configuredFeatures.getOrThrow(VegetationFeatures.LARGE_FERN),
                List.of(
                        RarityFilter.onAverageOnceEvery(4),
                        InSquarePlacement.spread(),
                        PlacementUtils.HEIGHTMAP,
                        BiomeFilter.biome(),
                        CountPlacement.of(96),
                        OffsetPlacement.ofTriangle(7, 3),
                        BlockPredicateFilter.forPredicate(BlockPredicate.ONLY_IN_AIR_PREDICATE)
                ));
        register(context, SPIRIT_TAIGA_GRASS_PLACED_KEY, configuredFeatures.getOrThrow(VegetationFeatures.TAIGA_GRASS),
                List.of(
                        CountPlacement.of(5),
                        InSquarePlacement.spread(),
                        PlacementUtils.HEIGHTMAP_WORLD_SURFACE,
                        BiomeFilter.biome(),
                        CountPlacement.of(32),
                        OffsetPlacement.ofTriangle(7, 3),
                        BlockPredicateFilter.forPredicate(BlockPredicate.ONLY_IN_AIR_PREDICATE)
                ));
        register(context, SPIRIT_BAMBOO_PLACED_KEY, configuredFeatures.getOrThrow(VegetationFeatures.BAMBOO_NO_PODZOL),
                List.of(
                        RarityFilter.onAverageOnceEvery(6),
                        InSquarePlacement.spread(),
                        PlacementUtils.HEIGHTMAP,
                        BiomeFilter.biome()
                ));

        register(context, SPIRIT_BLOSSOM_POND_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.SPIRIT_BLOSSOM_POND_KEY),
                List.of(
                        RarityFilter.onAverageOnceEvery(10),
                        InSquarePlacement.spread(),
                        PlacementUtils.HEIGHTMAP_WORLD_SURFACE,
                        BiomeFilter.biome()
                ));
        register(context, TWISTTHORN_POND_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.TWISTTHORN_POND_KEY),
                List.of(
                        RarityFilter.onAverageOnceEvery(12),
                        InSquarePlacement.spread(),
                        PlacementUtils.HEIGHTMAP_WORLD_SURFACE,
                        BiomeFilter.biome()
                ));
    }

    private static List<PlacementModifier> groundVegetation(int rarity, int ySpread) {
        List<PlacementModifier> modifiers = new ArrayList<>(List.of(
                RarityFilter.onAverageOnceEvery(rarity),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP,
                BlockPredicateFilter.forPredicate(
                        BlockPredicate.matchesTag(new BlockPos(0, -1, 0), ModTags.SPIRIT_VALID_GROUND)
                ),
                BiomeFilter.biome()
        ));
        modifiers.addAll(groundPatch(ySpread));
        return modifiers;
    }

    private static List<PlacementModifier> groundPatch(int ySpread) {
        return List.of(
                CountPlacement.of(42),
                OffsetPlacement.ofTriangle(6, ySpread),
                BlockPredicateFilter.forPredicate(BlockPredicate.allOf(
                        BlockPredicate.matchesBlocks(Blocks.AIR),
                        BlockPredicate.matchesTag(new BlockPos(0, -1, 0), ModTags.SPIRIT_VALID_GROUND)
                ))
        );
    }

    private static ResourceKey<PlacedFeature> registerKey(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, Identifier.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID, name));
    }

    private static void register(BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key, Holder<Feature> configuration,
                                 List<PlacementModifier> modifiers) {
        context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }
}
