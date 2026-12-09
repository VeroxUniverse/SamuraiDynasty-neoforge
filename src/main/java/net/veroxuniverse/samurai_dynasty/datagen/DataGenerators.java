package net.veroxuniverse.samurai_dynasty.datagen;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;

@EventBusSubscriber(modid = SamuraiDynastyMod.MOD_ID, value = Dist.CLIENT)
public class DataGenerators {

    @SubscribeEvent
    public static void gatherRegistryEntries(GatherDataRegistryEntriesEvent event) {
        event.gatherFor(SamuraiDynastyMod.MOD_ID)
                .recipe(ModRecipeProvider::new)
                .lootTable(new LootTableProvider.SubProviderEntry(ModBlockLootTableProvider::new, LootContextParamSets.BLOCK))
                .add(Registries.FEATURE, ModWorldGenProvider::bootstrapFeatures)
                .add(Registries.PLACED_FEATURE, ModWorldGenProvider::bootstrapPlacedFeatures);
    }

    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event) {
        event.createProvider(ModBlockTagGenerator::new);
        event.createProvider(ModItemTagGenerator::new);
        event.createProvider(ModLootModifierProvider::new);
        event.createProvider(ModDataMapProvider::new);
        event.createProvider(ModModelProvider::new);
    }
}
