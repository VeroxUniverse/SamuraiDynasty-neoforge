package net.veroxuniverse.samurai_dynasty.datagen;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.storage.loot.predicates.AllOfCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;
import net.neoforged.neoforge.common.loot.AddTableLootModifier;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootTableIdCondition;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.datagen.loot.ModLootModifier;
import net.veroxuniverse.samurai_dynasty.registry.ItemsRegistry;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class ModLootModifierProvider extends GlobalLootModifierProvider {
    public ModLootModifierProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, SamuraiDynastyMod.MOD_ID);
    }

    @Override
    protected void start() {

        add("spirit_template_from_jungle_temple", new ModLootModifier(AllOfCondition.allOf(
                LootItemRandomChanceCondition.randomChance(0.40f),
                new LootTableIdCondition.Builder(Identifier.parse("chests/jungle_temple"))).build(),
                ItemsRegistry.SPIRIT_UPGRADE_SMITHING_TEMEPLATE.get()));

        add("spirit_template_from_desert_pyramid", new ModLootModifier(AllOfCondition.allOf(
                LootItemRandomChanceCondition.randomChance(0.40f),
                new LootTableIdCondition.Builder(Identifier.parse("chests/desert_pyramid"))).build(),
                ItemsRegistry.SPIRIT_UPGRADE_SMITHING_TEMEPLATE.get()));

        add("spirit_template_from_simple_dungeon", new ModLootModifier(AllOfCondition.allOf(
                LootItemRandomChanceCondition.randomChance(0.2f),
                new LootTableIdCondition.Builder(Identifier.parse("chests/simple_dungeon"))).build(),
                ItemsRegistry.SPIRIT_UPGRADE_SMITHING_TEMEPLATE.get()));

        add("spirit_template_from_nether_fortress", new ModLootModifier(AllOfCondition.allOf(
                LootItemRandomChanceCondition.randomChance(0.5f),
                new LootTableIdCondition.Builder(Identifier.parse("chests/nether_bridge"))).build(),
                ItemsRegistry.SPIRIT_UPGRADE_SMITHING_TEMEPLATE.get()));

        add("spirit_template_from_nether_bastion1", new ModLootModifier(AllOfCondition.allOf(
                LootItemRandomChanceCondition.randomChance(0.75f),
                new LootTableIdCondition.Builder(Identifier.parse("chests/bastion_bridge"))).build(),
                ItemsRegistry.SPIRIT_UPGRADE_SMITHING_TEMEPLATE.get()));

        add("spirit_template_from_nether_bastion2", new ModLootModifier(AllOfCondition.allOf(
                LootItemRandomChanceCondition.randomChance(0.75f),
                new LootTableIdCondition.Builder(Identifier.parse("chests/bastion_treasure"))).build(),
                ItemsRegistry.SPIRIT_UPGRADE_SMITHING_TEMEPLATE.get()));

        add("spirit_template_from_nether_bastion3", new ModLootModifier(AllOfCondition.allOf(
                LootItemRandomChanceCondition.randomChance(0.75f),
                new LootTableIdCondition.Builder(Identifier.parse("chests/bastion_other"))).build(),
                ItemsRegistry.SPIRIT_UPGRADE_SMITHING_TEMEPLATE.get()));

        add("spirit_template_from_nether_bastion4", new ModLootModifier(AllOfCondition.allOf(
                LootItemRandomChanceCondition.randomChance(0.75f),
                new LootTableIdCondition.Builder(Identifier.parse("chests/bastion_hoglin_stable"))).build(),
                ItemsRegistry.SPIRIT_UPGRADE_SMITHING_TEMEPLATE.get()));

        add("spirit_template_from_ruined_portal", new ModLootModifier(AllOfCondition.allOf(
                LootItemRandomChanceCondition.randomChance(0.75f),
                new LootTableIdCondition.Builder(Identifier.parse("chests/ruined_portal"))).build(),
                ItemsRegistry.SPIRIT_UPGRADE_SMITHING_TEMEPLATE.get()));


        addMasks("masks_from_simple_dungeon", "chests/simple_dungeon", "chests/inject/masks_dungeon");
        addMasks("masks_from_nether_fortress", "chests/nether_bridge", "chests/inject/masks_nether");
        addMasks("masks_from_bastion_treasure", "chests/bastion_treasure", "chests/inject/masks_nether");
        addMasks("masks_from_bastion_other", "chests/bastion_other", "chests/inject/masks_nether");
        addMasks("masks_from_end_city", "chests/end_city_treasure", "chests/inject/masks_end");
    }

    private void addMasks(String name, String vanillaTable, String injectTable) {
        add(name, new AddTableLootModifier(Optional.of(Holder.direct(
                new LootTableIdCondition.Builder(Identifier.parse(vanillaTable)).build())), IGlobalLootModifier.DEFAULT_PRIORITY,
                ResourceKey.create(Registries.LOOT_TABLE, Identifier.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID, injectTable))));
    }
}
