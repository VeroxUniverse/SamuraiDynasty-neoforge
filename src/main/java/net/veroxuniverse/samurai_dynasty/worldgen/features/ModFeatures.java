package net.veroxuniverse.samurai_dynasty.worldgen.features;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;

public class ModFeatures {

    public static final DeferredRegister<MapCodec<? extends Feature>> FEATURES =
            DeferredRegister.create(Registries.FEATURE_TYPE, SamuraiDynastyMod.MOD_ID);

    public static final DeferredHolder<MapCodec<? extends Feature>, MapCodec<KoiPondConfiguration>> KOI_POND =
            FEATURES.register("koi_pond", () -> KoiPondConfiguration.CODEC);

    public static void register(IEventBus eventBus) {
        FEATURES.register(eventBus);
    }
}
