package net.veroxuniverse.samurai_dynasty.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ItemTagsProvider;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.registry.BlocksRegistry;
import net.veroxuniverse.samurai_dynasty.registry.ItemsRegistry;
import net.veroxuniverse.samurai_dynasty.utils.ModTags;

import java.util.concurrent.CompletableFuture;

public class ModItemTagGenerator extends ItemTagsProvider {
    public ModItemTagGenerator(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> pLookupProvider) {
        super(pOutput, pLookupProvider, SamuraiDynastyMod.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {
        tag(ItemTags.HEAD_ARMOR_ENCHANTABLE)
                .add(ItemsRegistry.STEEL_HELMET.key())
                .add(ItemsRegistry.STEEL_SAMURAI_HELMET.key())
                .add(ItemsRegistry.NETHERITE_SAMURAI_HELMET.key())
                .add(ItemsRegistry.LIGHT_SAMURAI_HELMET.key())
                .add(ItemsRegistry.MASTER_SAMURAI_HELMET.key())
                .add(ItemsRegistry.RAIJIN_SAMURAI_HELMET.key())
                .add(ItemsRegistry.STEEL_NINJA_HELMET.key())
                .add(ItemsRegistry.NETHERITE_NINJA_HELMET.key())
                .add(ItemsRegistry.STRAW_HAT.key());
        tag(ItemTags.CHEST_ARMOR_ENCHANTABLE)
                .add(ItemsRegistry.STEEL_CHESTPLATE.key())
                .add(ItemsRegistry.STEEL_SAMURAI_CHESTPLATE.key())
                .add(ItemsRegistry.NETHERITE_SAMURAI_CHESTPLATE.key())
                .add(ItemsRegistry.LIGHT_SAMURAI_CHESTPLATE.key())
                .add(ItemsRegistry.MASTER_SAMURAI_CHESTPLATE.key())
                .add(ItemsRegistry.RAIJIN_SAMURAI_CHESTPLATE.key())
                .add(ItemsRegistry.STEEL_NINJA_CHESTPLATE.key())
                .add(ItemsRegistry.NETHERITE_NINJA_CHESTPLATE.key())
                .add(ItemsRegistry.KIMONO.key());
        tag(ItemTags.LEG_ARMOR_ENCHANTABLE)
                .add(ItemsRegistry.STEEL_LEGGINGS.key())
                .add(ItemsRegistry.STEEL_SAMURAI_LEGGINGS.key())
                .add(ItemsRegistry.NETHERITE_SAMURAI_LEGGINGS.key())
                .add(ItemsRegistry.LIGHT_SAMURAI_LEGGINGS.key())
                .add(ItemsRegistry.MASTER_SAMURAI_LEGGINGS.key())
                .add(ItemsRegistry.RAIJIN_SAMURAI_LEGGINGS.key())
                .add(ItemsRegistry.NINJA_LEGGINGS.key());
        tag(ItemTags.FOOT_ARMOR_ENCHANTABLE)
                .add(ItemsRegistry.STEEL_BOOTS.key())
                .add(ItemsRegistry.STEEL_SAMURAI_BOOTS.key())
                .add(ItemsRegistry.NETHERITE_SAMURAI_BOOTS.key())
                .add(ItemsRegistry.LIGHT_SAMURAI_BOOTS.key())
                .add(ItemsRegistry.MASTER_SAMURAI_BOOTS.key())
                .add(ItemsRegistry.RAIJIN_SAMURAI_BOOTS.key())
                .add(ItemsRegistry.STEEL_NINJA_BOOTS.key())
                .add(ItemsRegistry.NETHERITE_NINJA_BOOTS.key());

        tag(Tags.Items.ARMORS)
                .add(ItemsRegistry.STEEL_HELMET.key())
                .add(ItemsRegistry.STEEL_SAMURAI_HELMET.key())
                .add(ItemsRegistry.NETHERITE_SAMURAI_HELMET.key())
                .add(ItemsRegistry.LIGHT_SAMURAI_HELMET.key())
                .add(ItemsRegistry.MASTER_SAMURAI_HELMET.key())
                .add(ItemsRegistry.RAIJIN_SAMURAI_HELMET.key())
                .add(ItemsRegistry.STEEL_NINJA_HELMET.key())
                .add(ItemsRegistry.NETHERITE_NINJA_HELMET.key())
                .add(ItemsRegistry.STRAW_HAT.key())
                .add(ItemsRegistry.STEEL_CHESTPLATE.key())
                .add(ItemsRegistry.STEEL_SAMURAI_CHESTPLATE.key())
                .add(ItemsRegistry.NETHERITE_SAMURAI_CHESTPLATE.key())
                .add(ItemsRegistry.LIGHT_SAMURAI_CHESTPLATE.key())
                .add(ItemsRegistry.MASTER_SAMURAI_CHESTPLATE.key())
                .add(ItemsRegistry.RAIJIN_SAMURAI_CHESTPLATE.key())
                .add(ItemsRegistry.STEEL_NINJA_CHESTPLATE.key())
                .add(ItemsRegistry.NETHERITE_NINJA_CHESTPLATE.key())
                .add(ItemsRegistry.KIMONO.key())
                .add(ItemsRegistry.STEEL_LEGGINGS.key())
                .add(ItemsRegistry.STEEL_SAMURAI_LEGGINGS.key())
                .add(ItemsRegistry.NETHERITE_SAMURAI_LEGGINGS.key())
                .add(ItemsRegistry.LIGHT_SAMURAI_LEGGINGS.key())
                .add(ItemsRegistry.MASTER_SAMURAI_LEGGINGS.key())
                .add(ItemsRegistry.RAIJIN_SAMURAI_LEGGINGS.key())
                .add(ItemsRegistry.NINJA_LEGGINGS.key())
                .add(ItemsRegistry.STEEL_BOOTS.key())
                .add(ItemsRegistry.STEEL_SAMURAI_BOOTS.key())
                .add(ItemsRegistry.NETHERITE_SAMURAI_BOOTS.key())
                .add(ItemsRegistry.LIGHT_SAMURAI_BOOTS.key())
                .add(ItemsRegistry.MASTER_SAMURAI_BOOTS.key())
                .add(ItemsRegistry.RAIJIN_SAMURAI_BOOTS.key())
                .add(ItemsRegistry.STEEL_NINJA_BOOTS.key())
                .add(ItemsRegistry.NETHERITE_NINJA_BOOTS.key());

        tag(ItemTags.BOW_ENCHANTABLE)
                .add(ItemsRegistry.YUMI.key())
                .add(ItemsRegistry.YUMI_TENGU.key());

        tag(ItemTags.SWORDS)
                .add(ItemsRegistry.KATANA.key())
                .add(ItemsRegistry.WAKIZASHI.key())
                .add(ItemsRegistry.NAGINATA.key())
                .add(ItemsRegistry.NAGAMAKI.key())
                .add(ItemsRegistry.SHUKO.key())
                .add(ItemsRegistry.TETSUBO.key())
                .add(ItemsRegistry.ODACHI.key())
                .add(ItemsRegistry.TONBUKIRI.key())
                .add(ItemsRegistry.KAMAYARI.key())
                .add(ItemsRegistry.MASAKARI.key())
                .add(ItemsRegistry.MASAKARI_NETHERITE.key())
                .add(ItemsRegistry.KUNAI.key())
                .add(ItemsRegistry.SAI.key())
                .add(ItemsRegistry.KABUTOWARI.key())
                .add(ItemsRegistry.KAMA.key())
                .add(ItemsRegistry.KAMA_NETHERITE.key())
                .add(ItemsRegistry.KATANA_NETHERITE.key())
                .add(ItemsRegistry.WAKIZASHI_NETHERITE.key())
                .add(ItemsRegistry.NAGINATA_NETHERITE.key())
                .add(ItemsRegistry.NAGAMAKI_NETHERITE.key())
                .add(ItemsRegistry.SHUKO_NETHERITE.key())
                .add(ItemsRegistry.TETSUBO_NETHERITE.key())
                .add(ItemsRegistry.ODACHI_NETHERITE.key())
                .add(ItemsRegistry.TONBUKIRI_NETHERITE.key())
                .add(ItemsRegistry.KAMAYARI_NETHERITE.key())
                .add(ItemsRegistry.KUNAI_NETHERITE.key())
                .add(ItemsRegistry.SAI_NETHERITE.key())
                .add(ItemsRegistry.KABUTOWARI_NETHERITE.key())
                .add(ItemsRegistry.ODACHI_ONI.key())
                .add(ItemsRegistry.KATANA_KITSUNE.key())
                .add(ItemsRegistry.KATANA_KITSUNE_BLUE.key())
                .add(ItemsRegistry.NAGAMAKI_ONIBI.key())
                .add(ItemsRegistry.KAMA_AKANAME.key())
                .add(ItemsRegistry.SAI_JOROGUMO.key());

        tag(ItemTags.LOGS_THAT_BURN)
                .add(itemKey(BlocksRegistry.SPIRIT_BLOSSOM_LOG))
                .add(itemKey(BlocksRegistry.STRIPPED_SPIRIT_BLOSSOM_LOG))
                .add(itemKey(BlocksRegistry.SPIRIT_BLOSSOM_WOOD))
                .add(itemKey(BlocksRegistry.STRIPPED_SPIRIT_BLOSSOM_WOOD))
                .add(itemKey(BlocksRegistry.TWISTTHORN_LOG))
                .add(itemKey(BlocksRegistry.STRIPPED_TWISTTHORN_LOG))
                .add(itemKey(BlocksRegistry.TWISTTHORN_WOOD))
                .add(itemKey(BlocksRegistry.STRIPPED_TWISTTHORN_WOOD));

        tag(ItemTags.PLANKS)
                .add(itemKey(BlocksRegistry.SPIRIT_BLOSSOM_PLANKS))
                .add(itemKey(BlocksRegistry.TWISTTHORN_PLANKS));

        tag(ItemTags.DIRT)
                .add(itemKey(BlocksRegistry.SPIRIT_MOSS_BLOCK));

        tag(ItemTags.DURABILITY_ENCHANTABLE)
                .add(ItemsRegistry.YUMI.key())
                .add(ItemsRegistry.YUMI_TENGU.key())
                .add(ItemsRegistry.STEEL_HELMET.key())
                .add(ItemsRegistry.STEEL_SAMURAI_HELMET.key())
                .add(ItemsRegistry.NETHERITE_SAMURAI_HELMET.key())
                .add(ItemsRegistry.LIGHT_SAMURAI_HELMET.key())
                .add(ItemsRegistry.MASTER_SAMURAI_HELMET.key())
                .add(ItemsRegistry.STEEL_NINJA_HELMET.key())
                .add(ItemsRegistry.NETHERITE_NINJA_HELMET.key())
                .add(ItemsRegistry.STRAW_HAT.key())
                .add(ItemsRegistry.STEEL_CHESTPLATE.key())
                .add(ItemsRegistry.STEEL_SAMURAI_CHESTPLATE.key())
                .add(ItemsRegistry.NETHERITE_SAMURAI_CHESTPLATE.key())
                .add(ItemsRegistry.LIGHT_SAMURAI_CHESTPLATE.key())
                .add(ItemsRegistry.MASTER_SAMURAI_CHESTPLATE.key())
                .add(ItemsRegistry.STEEL_NINJA_CHESTPLATE.key())
                .add(ItemsRegistry.NETHERITE_NINJA_CHESTPLATE.key())
                .add(ItemsRegistry.KIMONO.key())
                .add(ItemsRegistry.STEEL_LEGGINGS.key())
                .add(ItemsRegistry.STEEL_SAMURAI_LEGGINGS.key())
                .add(ItemsRegistry.NETHERITE_SAMURAI_LEGGINGS.key())
                .add(ItemsRegistry.LIGHT_SAMURAI_LEGGINGS.key())
                .add(ItemsRegistry.MASTER_SAMURAI_LEGGINGS.key())
                .add(ItemsRegistry.NINJA_LEGGINGS.key())
                .add(ItemsRegistry.STEEL_BOOTS.key())
                .add(ItemsRegistry.STEEL_SAMURAI_BOOTS.key())
                .add(ItemsRegistry.NETHERITE_SAMURAI_BOOTS.key())
                .add(ItemsRegistry.LIGHT_SAMURAI_BOOTS.key())
                .add(ItemsRegistry.MASTER_SAMURAI_BOOTS.key())
                .add(ItemsRegistry.STEEL_NINJA_BOOTS.key())
                .add(ItemsRegistry.NETHERITE_NINJA_BOOTS.key());

        tag(ModTags.Items.STEEL_TOOL_MATERIALS)
                .add(ItemsRegistry.STEEL_INGOT.key());

        tag(ModTags.Items.REPAIRS_STEEL_ARMOR)
                .add(ItemsRegistry.STEEL_INGOT.key());

        tag(ModTags.Items.REPAIRS_STRAW_ARMOR)
                .add(itemKey(Items.WHEAT));

        tag(ModTags.Items.REPAIRS_CLOTH_ARMOR)
                .add(ItemsRegistry.CLOTH.key());

        tag(ModTags.Items.REPAIRS_RAIJIN_ARMOR);

        tag(ItemTags.LOOM_PATTERNS)
                .add(ItemsRegistry.LOTUS_BANNER_PATTERN.key());
    }

    private static ResourceKey<Item> itemKey(ItemLike itemLike) {
        return itemLike.asItem().builtInRegistryHolder().key();
    }
}
