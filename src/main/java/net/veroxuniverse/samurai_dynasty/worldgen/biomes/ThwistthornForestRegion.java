package net.veroxuniverse.samurai_dynasty.worldgen.biomes;

import com.mojang.datafixers.util.Pair;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate;
import terrablender.api.ParameterUtils;
import terrablender.api.Region;
import terrablender.api.RegionType;
import terrablender.api.VanillaParameterOverlayBuilder;

import java.util.function.Consumer;

public class ThwistthornForestRegion extends Region {

    private static final ParameterUtils.Temperature[] TEMPERATURES = {
            ParameterUtils.Temperature.COOL,
            ParameterUtils.Temperature.NEUTRAL
    };

    private static final ParameterUtils.Humidity[] HUMIDITIES = {
            ParameterUtils.Humidity.NEUTRAL,
            ParameterUtils.Humidity.WET,
            ParameterUtils.Humidity.HUMID
    };

    private static final ParameterUtils.Erosion[] EROSIONS = {
            ParameterUtils.Erosion.EROSION_1,
            ParameterUtils.Erosion.EROSION_2,
            ParameterUtils.Erosion.EROSION_3,
            ParameterUtils.Erosion.EROSION_4
    };

    private static final ParameterUtils.Weirdness[] WEIRDNESSES = {
            ParameterUtils.Weirdness.MID_SLICE_NORMAL_ASCENDING,
            ParameterUtils.Weirdness.MID_SLICE_NORMAL_DESCENDING,
            ParameterUtils.Weirdness.MID_SLICE_VARIANT_ASCENDING,
            ParameterUtils.Weirdness.MID_SLICE_VARIANT_DESCENDING,
            ParameterUtils.Weirdness.HIGH_SLICE_NORMAL_ASCENDING,
            ParameterUtils.Weirdness.HIGH_SLICE_NORMAL_DESCENDING,
            ParameterUtils.Weirdness.HIGH_SLICE_VARIANT_ASCENDING,
            ParameterUtils.Weirdness.HIGH_SLICE_VARIANT_DESCENDING
    };

    public ThwistthornForestRegion(ResourceLocation name, int weight) {
        super(name, RegionType.OVERWORLD, weight);
    }

    @Override
    public void addBiomes(Registry<Biome> registry,
                          Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper) {

        VanillaParameterOverlayBuilder builder = new VanillaParameterOverlayBuilder();

        for (ParameterUtils.Temperature temperature : TEMPERATURES) {
            for (ParameterUtils.Humidity humidity : HUMIDITIES) {
                for (ParameterUtils.Erosion erosion : EROSIONS) {
                    for (ParameterUtils.Weirdness weirdness : WEIRDNESSES) {
                        new ParameterUtils.ParameterPointListBuilder()
                                .temperature(temperature)
                                .humidity(humidity)
                                .continentalness(ParameterUtils.Continentalness.span(
                                        ParameterUtils.Continentalness.MID_INLAND,
                                        ParameterUtils.Continentalness.FAR_INLAND
                                ))
                                .erosion(erosion)
                                .depth(ParameterUtils.Depth.SURFACE)
                                .weirdness(weirdness)
                                .build()
                                .forEach(point -> builder.add(point, ModBiomes.TWISTTHORN_FOREST));
                    }
                }
            }
        }

        builder.build().forEach(mapper);
    }
}
