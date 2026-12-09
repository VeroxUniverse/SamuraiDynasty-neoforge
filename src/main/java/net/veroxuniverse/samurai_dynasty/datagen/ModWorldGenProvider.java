package net.veroxuniverse.samurai_dynasty.datagen;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.veroxuniverse.samurai_dynasty.worldgen.ModConfiguredFeatures;
import net.veroxuniverse.samurai_dynasty.worldgen.ModPlacedFeatures;
import net.veroxuniverse.samurai_dynasty.worldgen.features.ModTreeConfiguredFeatures;
import net.veroxuniverse.samurai_dynasty.worldgen.features.ModTreePlacedFeatures;

public final class ModWorldGenProvider {

    private ModWorldGenProvider() {
    }

    public static void bootstrapFeatures(BootstrapContext<Feature> context) {
        ModConfiguredFeatures.bootstrap(context);

        ModTreeConfiguredFeatures.CONFIGURED_FEATURES_MOD.forEach((configuredFeatureResourceKey, configuredFeatureFactory) ->
                context.register(configuredFeatureResourceKey, configuredFeatureFactory.generate(context))
        );
    }

    public static void bootstrapPlacedFeatures(BootstrapContext<PlacedFeature> context) {
        ModPlacedFeatures.bootstrap(context);

        ModTreePlacedFeatures.PLACED_FEATURES_MOD.forEach((placedFeatureResourceKey, placedFeatureFactory) ->
                context.register(placedFeatureResourceKey, placedFeatureFactory.generate(context.lookup(Registries.FEATURE)))
        );
    }
}
