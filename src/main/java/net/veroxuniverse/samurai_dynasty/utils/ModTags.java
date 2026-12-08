package net.veroxuniverse.samurai_dynasty.utils;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BannerPattern;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;

public class ModTags {

    public static final TagKey<Block> SPIRIT_VALID_GROUND = createBlockTag("spirit_valid_ground");

    public static final TagKey<BannerPattern> LOTUS_PATTERN_ITEM = TagKey.create(
            Registries.BANNER_PATTERN,
            Identifier.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID, "pattern_item/lotus")
    );

    private static TagKey<Block> createBlockTag(String name) {
        return TagKey.create(
                Registries.BLOCK,
                Identifier.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID, name)
        );
    }

    public static class Items {

        public static final TagKey<Item> STEEL_TOOL_MATERIALS = createItemTag("steel_tool_materials");
        public static final TagKey<Item> REPAIRS_STEEL_ARMOR = createItemTag("repairs_steel_armor");
        public static final TagKey<Item> REPAIRS_STRAW_ARMOR = createItemTag("repairs_straw_armor");
        public static final TagKey<Item> REPAIRS_CLOTH_ARMOR = createItemTag("repairs_cloth_armor");
        public static final TagKey<Item> REPAIRS_RAIJIN_ARMOR = createItemTag("repairs_raijin_armor");

        private static TagKey<Item> createItemTag(String name) {
            return TagKey.create(
                    Registries.ITEM,
                    Identifier.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID, name)
            );
        }
    }

    public static class Enchantments {

        public static final TagKey<Enchantment> HAS_SHARPNESS =
                createEnchantmentTag("has_sharpness");

        private static TagKey<Enchantment> createEnchantmentTag(String name) {
            return TagKey.create(
                    Registries.ENCHANTMENT,
                    Identifier.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID, name)
            );
        }
    }

}
