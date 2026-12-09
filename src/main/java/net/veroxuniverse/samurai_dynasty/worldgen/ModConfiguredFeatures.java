package net.veroxuniverse.samurai_dynasty.worldgen;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.BlockBlobFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.SimpleBlockFeature;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.registry.BlocksRegistry;
import net.veroxuniverse.samurai_dynasty.worldgen.features.KoiPondConfiguration;

public class ModConfiguredFeatures {

    public static final ResourceKey<Feature> SPIDER_LILLY_KEY = registerKey("spider_lilly");
    public static final ResourceKey<Feature> TWISTTHORN_PETALS_KEY = registerKey("twistthorn_petals");
    public static final ResourceKey<Feature> SPIRIT_BLOSSOM_PETALS_KEY = registerKey("spirit_blossom_petals");
    public static final ResourceKey<Feature> MOSS_KEY = registerKey("moss");

    public static final ResourceKey<Feature> ANDESITE_ROCK_KEY = registerKey("andesite_rock");
    public static final ResourceKey<Feature> SPIRIT_STONE_ROCK_KEY = registerKey("spirit_stone_rock");

    public static final ResourceKey<Feature> SPIRIT_BLOSSOM_POND_KEY = registerKey("spirit_blossom_pond");
    public static final ResourceKey<Feature> TWISTTHORN_POND_KEY = registerKey("twistthorn_pond");

    public static void bootstrap(BootstrapContext<Feature> context) {

        context.register(SPIDER_LILLY_KEY, simpleBlock(BlocksRegistry.SPIDER_LILLY.get()));
        context.register(TWISTTHORN_PETALS_KEY, simpleBlock(BlocksRegistry.TWISTTHORN_PETALS.get()));
        context.register(SPIRIT_BLOSSOM_PETALS_KEY, simpleBlock(BlocksRegistry.SPIRIT_BLOSSOM_PETALS.get()));
        context.register(MOSS_KEY, simpleBlock(Blocks.MOSS_CARPET));

        context.register(ANDESITE_ROCK_KEY, forestRock(Blocks.ANDESITE.defaultBlockState()));
        context.register(SPIRIT_STONE_ROCK_KEY, forestRock(BlocksRegistry.SPIRIT_STONE.get().defaultBlockState()));

        context.register(SPIRIT_BLOSSOM_POND_KEY, new KoiPondConfiguration(
                new WeightedStateProvider(WeightedList.<BlockState>builder()
                        .add(Blocks.SAND.defaultBlockState(), 3)
                        .add(Blocks.GRAVEL.defaultBlockState(), 1)),
                new WeightedStateProvider(WeightedList.<BlockState>builder()
                        .add(Blocks.SAND.defaultBlockState(), 2)
                        .add(Blocks.CLAY.defaultBlockState(), 1)
                        .add(Blocks.GRAVEL.defaultBlockState(), 1)),
                new WeightedStateProvider(WeightedList.<BlockState>builder()
                        .add(Blocks.ANDESITE.defaultBlockState(), 2)
                        .add(Blocks.MOSSY_COBBLESTONE.defaultBlockState(), 1)
                        .add(BlocksRegistry.SPIRIT_STONE.get().defaultBlockState(), 1)),
                3, 5, 0.85F, 0.15F, 0.08F, 3));

        context.register(TWISTTHORN_POND_KEY, new KoiPondConfiguration(
                new WeightedStateProvider(WeightedList.<BlockState>builder()
                        .add(Blocks.MUD.defaultBlockState(), 2)
                        .add(Blocks.COARSE_DIRT.defaultBlockState(), 1)),
                new WeightedStateProvider(WeightedList.<BlockState>builder()
                        .add(Blocks.MUD.defaultBlockState(), 2)
                        .add(Blocks.CLAY.defaultBlockState(), 1)),
                new WeightedStateProvider(WeightedList.<BlockState>builder()
                        .add(Blocks.MOSSY_COBBLESTONE.defaultBlockState(), 2)
                        .add(Blocks.ANDESITE.defaultBlockState(), 1)),
                2, 4, 0.75F, 0.22F, 0.04F, 2));
    }

    private static Feature simpleBlock(Block block) {
        return new SimpleBlockFeature(BlockStateProvider.of(block));
    }

    private static Feature forestRock(BlockState state) {
        return new BlockBlobFeature(state, BlockPredicate.matchesTag(BlockTags.FOREST_ROCK_CAN_PLACE_ON));
    }

    public static ResourceKey<Feature> registerKey(String name) {
        return ResourceKey.create(Registries.FEATURE, Identifier.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID, name));
    }
}
