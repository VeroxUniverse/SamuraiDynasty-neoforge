package net.veroxuniverse.samurai_dynasty.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;
import net.neoforged.neoforge.registries.datamaps.builtin.Transformable;
import net.veroxuniverse.samurai_dynasty.registry.BlocksRegistry;

import java.util.concurrent.CompletableFuture;

public class ModDataMapProvider extends DataMapProvider {

    public ModDataMapProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(packOutput, lookupProvider);
    }

    @Override
    protected void gather(HolderLookup.Provider provider) {
        this.builder(NeoForgeDataMaps.TRANSFORMABLES)
                .add(BlocksRegistry.TWISTTHORN_LOG, Transformable.stripping(BlocksRegistry.TWISTTHORN_LOG.get(), BlocksRegistry.STRIPPED_TWISTTHORN_LOG.get()), false)
                .add(BlocksRegistry.TWISTTHORN_WOOD, Transformable.stripping(BlocksRegistry.TWISTTHORN_WOOD.get(), BlocksRegistry.STRIPPED_TWISTTHORN_WOOD.get()), false);
    }
}
