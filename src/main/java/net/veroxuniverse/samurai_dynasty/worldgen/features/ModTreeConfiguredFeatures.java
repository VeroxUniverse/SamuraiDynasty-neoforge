package net.veroxuniverse.samurai_dynasty.worldgen.features;

import com.google.common.collect.ImmutableList;
import dev.corgitaco.ohthetreesyoullgrow.world.level.levelgen.feature.configurations.TreeFromStructureNBTConfigV2;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.RandomSelectorFeature;
import net.minecraft.world.level.levelgen.feature.WeightedPlacedFeature;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.RuleBasedStateProvider;
import net.minecraft.world.level.levelgen.feature.treedecorators.AlterGroundDecorator;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.registry.BlocksRegistry;
import net.veroxuniverse.samurai_dynasty.worldgen.features.decorators.BranchTreeDecorator;
import net.veroxuniverse.samurai_dynasty.worldgen.features.decorators.RootTreeDecorator;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

public class ModTreeConfiguredFeatures {

    public static Identifier createLocation(String path) {
        return Identifier.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID, path);
    }

    public static AlterGroundDecorator spiritMossBlockDecorator() {
        return new AlterGroundDecorator(Holder.direct(RuleBasedStateProvider.ifTrueThenProvide(BlockPredicate.matchesTag(BlockTags.DIRT), BlocksRegistry.SPIRIT_MOSS_BLOCK.get())));
    }

    public static AlterGroundDecorator mossBlockDecorator() {
        return new AlterGroundDecorator(Holder.direct(RuleBasedStateProvider.ifTrueThenProvide(BlockPredicate.matchesTag(BlockTags.DIRT), Blocks.MOSS_BLOCK)));
    }

    public static RootTreeDecorator spiritWoodRootDecorator() {
        return new RootTreeDecorator(0.5F, BlockStateProvider.of(BlocksRegistry.TWISTTHORN_ROOTS.get()));
    }

    public static BranchTreeDecorator spiritWoodCrownBranchDecorator() {
        return new BranchTreeDecorator(0.55F, BlockStateProvider.of(BlocksRegistry.TWISTTHORN_BRANCH.get()), true, 0, -1);
    }

    public static BranchTreeDecorator spiritWoodTrunkBranchDecorator() {
        return new BranchTreeDecorator(0.5F, BlockStateProvider.of(BlocksRegistry.TWISTTHORN_BRANCH.get()), false, 0, 2);
    }

    public static RootTreeDecorator spiritBlossomRootDecorator() {
        return new RootTreeDecorator(0.5F, BlockStateProvider.of(BlocksRegistry.SPIRIT_BLOSSOM_ROOTS.get()));
    }

    public static BranchTreeDecorator spiritBlossomCrownBranchDecorator() {
        return new BranchTreeDecorator(0.55F, BlockStateProvider.of(BlocksRegistry.SPIRIT_BLOSSOM_BRANCH.get()), true, 0, -1);
    }

    public static BranchTreeDecorator spiritBlossomTrunkBranchDecorator() {
        return new BranchTreeDecorator(0.5F, BlockStateProvider.of(BlocksRegistry.SPIRIT_BLOSSOM_BRANCH.get()), false, 0, 2);
    }

    public static final Map<ResourceKey<Feature>, ConfiguredFeatureFactory> CONFIGURED_FEATURES_MOD = new Reference2ObjectOpenHashMap<>();

    public static final ResourceKey<Feature> TWISTTHORN_TREE1 =
            createConfiguredFeature("twistthorn_tree1", ctx -> new TreeFromStructureNBTConfigV2.Builder()
                    .baseLocation(createLocation("features/trees/twistthorn_tree/twistthorn_tree_trunk1"))
                    .canopyLocation(createLocation("features/trees/twistthorn_tree/twistthorn_tree_canopy1"))
                    .height(UniformInt.of(5, 6))
                    .logProvider(BlockStateProvider.of(BlocksRegistry.TWISTTHORN_WOOD.get()))
                    .leavesProvider(BlockStateProvider.of(BlocksRegistry.TWISTTHORN_LEAVES.get()))
                    .logTarget(Set.of(BlocksRegistry.TWISTTHORN_WOOD.get()))
                    .leavesTarget(List.of(BlocksRegistry.TWISTTHORN_LEAVES.get()))
                    .growableOn(BlockPredicate.matchesTag(BlockTags.DIRT))
                    .leavesPlacementFilter(BlockPredicate.replaceable())
                    .maxLogDepth(3)
                    .treeDecorators(ImmutableList.of(spiritMossBlockDecorator(), spiritWoodRootDecorator(), spiritWoodCrownBranchDecorator(), spiritWoodTrunkBranchDecorator()))
                    .orientation(TreeFromStructureNBTConfigV2.Orientation.STANDARD)
                    .build());

    public static final ResourceKey<Feature> TWISTTHORN_TREE2 =
            createConfiguredFeature("twistthorn_tree2", ctx -> new TreeFromStructureNBTConfigV2.Builder()
                    .baseLocation(createLocation("features/trees/twistthorn_tree/twistthorn_tree_trunk2"))
                    .canopyLocation(createLocation("features/trees/twistthorn_tree/twistthorn_tree_canopy2"))
                    .height(UniformInt.of(5, 6))
                    .logProvider(BlockStateProvider.of(BlocksRegistry.TWISTTHORN_WOOD.get()))
                    .leavesProvider(BlockStateProvider.of(BlocksRegistry.TWISTTHORN_LEAVES.get()))
                    .logTarget(Set.of(BlocksRegistry.TWISTTHORN_WOOD.get()))
                    .leavesTarget(List.of(BlocksRegistry.TWISTTHORN_LEAVES.get()))
                    .growableOn(BlockPredicate.matchesTag(BlockTags.DIRT))
                    .leavesPlacementFilter(BlockPredicate.replaceable())
                    .maxLogDepth(3)
                    .treeDecorators(ImmutableList.of(spiritMossBlockDecorator(), spiritWoodRootDecorator(), spiritWoodCrownBranchDecorator(), spiritWoodTrunkBranchDecorator()))
                    .orientation(TreeFromStructureNBTConfigV2.Orientation.STANDARD)
                    .build());

    public static final ResourceKey<Feature> TWISTTHORN_TREE3 =
            createConfiguredFeature("twistthorn_tree3", ctx -> new TreeFromStructureNBTConfigV2.Builder()
                    .baseLocation(createLocation("features/trees/twistthorn_tree/twistthorn_tree_trunk3"))
                    .canopyLocation(createLocation("features/trees/twistthorn_tree/twistthorn_tree_canopy3"))
                    .height(UniformInt.of(5, 10))
                    .logProvider(BlockStateProvider.of(BlocksRegistry.TWISTTHORN_WOOD.get()))
                    .leavesProvider(BlockStateProvider.of(BlocksRegistry.TWISTTHORN_LEAVES.get()))
                    .logTarget(Set.of(BlocksRegistry.TWISTTHORN_WOOD.get()))
                    .leavesTarget(List.of(BlocksRegistry.TWISTTHORN_LEAVES.get()))
                    .growableOn(BlockPredicate.matchesTag(BlockTags.DIRT))
                    .leavesPlacementFilter(BlockPredicate.replaceable())
                    .maxLogDepth(3)
                    .treeDecorators(ImmutableList.of(spiritMossBlockDecorator(), spiritWoodRootDecorator(), spiritWoodCrownBranchDecorator(), spiritWoodTrunkBranchDecorator()))
                    .orientation(TreeFromStructureNBTConfigV2.Orientation.STANDARD)
                    .build());

    public static final ResourceKey<Feature> TWISTTHORN_TREES = createConfiguredFeature("twistthorn_trees",
            (configuredFeatureBootstrapContext) -> {
                HolderGetter<Feature> lookup = configuredFeatureBootstrapContext.lookup(Registries.FEATURE);
                return new RandomSelectorFeature(ImmutableList.of(
                        new WeightedPlacedFeature(createPlacedFeatureDirect(lookup.getOrThrow(TWISTTHORN_TREE2)), 0.15F),
                        new WeightedPlacedFeature(createPlacedFeatureDirect(lookup.getOrThrow(TWISTTHORN_TREE3)), 0.35F)),
                        createPlacedFeatureDirect(lookup.getOrThrow(TWISTTHORN_TREE1)));
            }
    );

    public static final ResourceKey<Feature> SPIRIT_BLOSSOM_TREE1 =
            createConfiguredFeature("spirit_blossom_tree1", ctx -> new TreeFromStructureNBTConfigV2.Builder()
                    .baseLocation(createLocation("features/trees/spirit_blossom_tree/spirit_blossom_tree_trunk1"))
                    .canopyLocation(createLocation("features/trees/spirit_blossom_tree/spirit_blossom_tree_canopy1"))
                    .height(UniformInt.of(7, 8))
                    .logProvider(BlockStateProvider.of(BlocksRegistry.SPIRIT_BLOSSOM_WOOD.get()))
                    .leavesProvider(BlockStateProvider.of(BlocksRegistry.SPIRIT_BLOSSOM_LEAVES.get()))
                    .logTarget(Set.of(BlocksRegistry.SPIRIT_BLOSSOM_WOOD.get()))
                    .leavesTarget(List.of(BlocksRegistry.SPIRIT_BLOSSOM_LEAVES.get()))
                    .growableOn(BlockPredicate.anyOf(
                            BlockPredicate.matchesTag(BlockTags.DIRT),
                            BlockPredicate.matchesBlocks(Blocks.MOSS_BLOCK))
                    )
                    .leavesPlacementFilter(BlockPredicate.replaceable())
                    .maxLogDepth(3)
                    .treeDecorators(ImmutableList.of(mossBlockDecorator(), spiritBlossomRootDecorator(), spiritBlossomCrownBranchDecorator(), spiritBlossomTrunkBranchDecorator()))
                    .orientation(TreeFromStructureNBTConfigV2.Orientation.STANDARD)
                    .build());

    public static final ResourceKey<Feature> SPIRIT_BLOSSOM_TREE2 =
            createConfiguredFeature("spirit_blossom_tree2", ctx -> new TreeFromStructureNBTConfigV2.Builder()
                    .baseLocation(createLocation("features/trees/spirit_blossom_tree/spirit_blossom_tree_trunk2"))
                    .canopyLocation(createLocation("features/trees/spirit_blossom_tree/spirit_blossom_tree_canopy2"))
                    .height(UniformInt.of(5, 8))
                    .logProvider(BlockStateProvider.of(BlocksRegistry.SPIRIT_BLOSSOM_WOOD.get()))
                    .leavesProvider(BlockStateProvider.of(BlocksRegistry.SPIRIT_BLOSSOM_LEAVES.get()))
                    .logTarget(Set.of(BlocksRegistry.SPIRIT_BLOSSOM_WOOD.get()))
                    .leavesTarget(List.of(BlocksRegistry.SPIRIT_BLOSSOM_LEAVES.get()))
                    .growableOn(BlockPredicate.anyOf(
                            BlockPredicate.matchesTag(BlockTags.DIRT),
                            BlockPredicate.matchesBlocks(Blocks.MOSS_BLOCK))
                    )
                    .leavesPlacementFilter(BlockPredicate.replaceable())
                    .maxLogDepth(3)
                    .treeDecorators(ImmutableList.of(mossBlockDecorator(), spiritBlossomRootDecorator(), spiritBlossomCrownBranchDecorator(), spiritBlossomTrunkBranchDecorator()))
                    .orientation(TreeFromStructureNBTConfigV2.Orientation.STANDARD)
                    .build());

    public static final ResourceKey<Feature> SPIRIT_BLOSSOM_TREES = createConfiguredFeature("spirit_blossom_trees",
            (configuredFeatureBootstrapContext) -> {
                HolderGetter<Feature> lookup = configuredFeatureBootstrapContext.lookup(Registries.FEATURE);
                return new RandomSelectorFeature(ImmutableList.of(
                        new WeightedPlacedFeature(createPlacedFeatureDirect(lookup.getOrThrow(SPIRIT_BLOSSOM_TREE1)), 0.35F)),
                        createPlacedFeatureDirect(lookup.getOrThrow(SPIRIT_BLOSSOM_TREE2)));
            }
    );

    private static ResourceKey<Feature> createConfiguredFeature(String id, Function<BootstrapContext<Feature>, ? extends Feature> feature) {
        Identifier location = createLocation(id);

        ResourceKey<Feature> featureResourceKey = ResourceKey.create(Registries.FEATURE, location);

        CONFIGURED_FEATURES_MOD.put(featureResourceKey, feature::apply);

        return featureResourceKey;
    }

    public static Holder<PlacedFeature> createPlacedFeatureDirect(Holder<Feature> feature, PlacementModifier... placementModifiers) {
        return createPlacedFeatureDirect(feature, List.of(placementModifiers));
    }

    public static Holder<PlacedFeature> createPlacedFeatureDirect(Holder<Feature> feature, List<PlacementModifier> placementModifiers) {
        return Holder.direct(new PlacedFeature(feature, placementModifiers));
    }

    public static void register() {
    }


    @FunctionalInterface
    public interface ConfiguredFeatureFactory {
        Feature generate(BootstrapContext<Feature> context);
    }
}