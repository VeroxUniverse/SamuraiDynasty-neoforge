package net.veroxuniverse.samurai_dynasty.worldgen.features;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

public record KoiPondConfiguration(BlockStateProvider shore,
                                   BlockStateProvider bottom,
                                   BlockStateProvider rock,
                                   int minRadius,
                                   int maxRadius,
                                   float shoreChance,
                                   float lilyPadChance,
                                   float reedChance,
                                   int maxRocks) implements FeatureConfiguration {

    public static final Codec<KoiPondConfiguration> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            BlockStateProvider.CODEC.fieldOf("shore").forGetter(KoiPondConfiguration::shore),
            BlockStateProvider.CODEC.fieldOf("bottom").forGetter(KoiPondConfiguration::bottom),
            BlockStateProvider.CODEC.fieldOf("rock").forGetter(KoiPondConfiguration::rock),
            Codec.intRange(2, 7).fieldOf("min_radius").forGetter(KoiPondConfiguration::minRadius),
            Codec.intRange(2, 7).fieldOf("max_radius").forGetter(KoiPondConfiguration::maxRadius),
            Codec.floatRange(0.0F, 1.0F).fieldOf("shore_chance").forGetter(KoiPondConfiguration::shoreChance),
            Codec.floatRange(0.0F, 1.0F).fieldOf("lily_pad_chance").forGetter(KoiPondConfiguration::lilyPadChance),
            Codec.floatRange(0.0F, 1.0F).fieldOf("reed_chance").forGetter(KoiPondConfiguration::reedChance),
            Codec.intRange(0, 6).fieldOf("max_rocks").forGetter(KoiPondConfiguration::maxRocks)
    ).apply(instance, KoiPondConfiguration::new));
}
