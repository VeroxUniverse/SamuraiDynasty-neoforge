package net.veroxuniverse.samurai_dynasty.worldgen;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.random.SimpleWeightedRandomList;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.BlockStateConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.RandomPatchConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.registry.BlocksRegistry;
import net.veroxuniverse.samurai_dynasty.utils.ModTags;
import net.veroxuniverse.samurai_dynasty.worldgen.features.KoiPondConfiguration;
import net.veroxuniverse.samurai_dynasty.worldgen.features.ModFeatures;

public class ModConfiguredFeatures {

    public static final ResourceKey<ConfiguredFeature<?, ?>> SPIDER_LILLY_KEY = registerKey("spider_lilly");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TWISTTHORN_PETALS_KEY = registerKey("twistthorn_petals");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SPIRIT_BLOSSOM_PETALS_KEY = registerKey("spirit_blossom_petals");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MOSS_KEY = registerKey("moss");

    public static final ResourceKey<ConfiguredFeature<?, ?>> ANDESITE_ROCK_KEY = registerKey("andesite_rock");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SPIRIT_STONE_ROCK_KEY = registerKey("spirit_stone_rock");

    public static final ResourceKey<ConfiguredFeature<?, ?>> SPIRIT_BLOSSOM_POND_KEY = registerKey("spirit_blossom_pond");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TWISTTHORN_POND_KEY = registerKey("twistthorn_pond");


    public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {

        register(context, SPIDER_LILLY_KEY, Feature.FLOWER, groundPatch(BlocksRegistry.SPIDER_LILLY.get(), 2));
        register(context, TWISTTHORN_PETALS_KEY, Feature.FLOWER, groundPatch(BlocksRegistry.TWISTTHORN_PETALS.get(), 1));
        register(context, SPIRIT_BLOSSOM_PETALS_KEY, Feature.FLOWER, groundPatch(BlocksRegistry.SPIRIT_BLOSSOM_PETALS.get(), 1));
        register(context, MOSS_KEY, Feature.FLOWER, groundPatch(Blocks.MOSS_CARPET, 1));

        register(context, ANDESITE_ROCK_KEY, Feature.FOREST_ROCK,
                new BlockStateConfiguration(Blocks.ANDESITE.defaultBlockState()));
        register(context, SPIRIT_STONE_ROCK_KEY, Feature.FOREST_ROCK,
                new BlockStateConfiguration(BlocksRegistry.SPIRIT_STONE.get().defaultBlockState()));

        register(context, SPIRIT_BLOSSOM_POND_KEY, ModFeatures.KOI_POND.get(), new KoiPondConfiguration(
                new WeightedStateProvider(SimpleWeightedRandomList.<BlockState>builder()
                        .add(Blocks.SAND.defaultBlockState(), 3)
                        .add(Blocks.GRAVEL.defaultBlockState(), 1)),
                new WeightedStateProvider(SimpleWeightedRandomList.<BlockState>builder()
                        .add(Blocks.SAND.defaultBlockState(), 2)
                        .add(Blocks.CLAY.defaultBlockState(), 1)
                        .add(Blocks.GRAVEL.defaultBlockState(), 1)),
                new WeightedStateProvider(SimpleWeightedRandomList.<BlockState>builder()
                        .add(Blocks.ANDESITE.defaultBlockState(), 2)
                        .add(Blocks.MOSSY_COBBLESTONE.defaultBlockState(), 1)
                        .add(BlocksRegistry.SPIRIT_STONE.get().defaultBlockState(), 1)),
                3, 5, 0.85F, 0.15F, 0.08F, 3));

        register(context, TWISTTHORN_POND_KEY, ModFeatures.KOI_POND.get(), new KoiPondConfiguration(
                new WeightedStateProvider(SimpleWeightedRandomList.<BlockState>builder()
                        .add(Blocks.MUD.defaultBlockState(), 2)
                        .add(Blocks.COARSE_DIRT.defaultBlockState(), 1)),
                new WeightedStateProvider(SimpleWeightedRandomList.<BlockState>builder()
                        .add(Blocks.MUD.defaultBlockState(), 2)
                        .add(Blocks.CLAY.defaultBlockState(), 1)),
                new WeightedStateProvider(SimpleWeightedRandomList.<BlockState>builder()
                        .add(Blocks.MOSSY_COBBLESTONE.defaultBlockState(), 2)
                        .add(Blocks.ANDESITE.defaultBlockState(), 1)),
                2, 4, 0.75F, 0.22F, 0.04F, 2));
    }

    private static RandomPatchConfiguration groundPatch(Block block, int ySpread) {
        return new RandomPatchConfiguration(42, 6, ySpread,
                PlacementUtils.filtered(Feature.SIMPLE_BLOCK,
                        new SimpleBlockConfiguration(BlockStateProvider.simple(block)),
                        BlockPredicate.allOf(
                                BlockPredicate.matchesBlocks(Blocks.AIR),
                                BlockPredicate.matchesTag(new BlockPos(0, -1, 0), ModTags.SPIRIT_VALID_GROUND)
                        )));
    }

    public static ResourceKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID, name));
    }

    private static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(BootstrapContext<ConfiguredFeature<?, ?>> context, ResourceKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }
}
