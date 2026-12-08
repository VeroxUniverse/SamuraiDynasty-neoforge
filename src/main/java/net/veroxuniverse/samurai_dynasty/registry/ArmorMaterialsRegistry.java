package net.veroxuniverse.samurai_dynasty.registry;

import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.item.equipment.Equippable;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.utils.ModTags;

import java.util.EnumMap;
import java.util.Map;

public class ArmorMaterialsRegistry {

    public static final ArmorMaterial NINJA_STEEL = new ArmorMaterial(
            33, defense(2, 3, 6, 2), 12, SoundEvents.ARMOR_EQUIP_IRON, 0.5F, 0.0F,
            ModTags.Items.REPAIRS_STEEL_ARMOR, asset("ninja_steel"));

    public static final ArmorMaterial NINJA_NETHERITE = new ArmorMaterial(
            37, defense(3, 6, 8, 3), 25, SoundEvents.ARMOR_EQUIP_NETHERITE, 3.0F, 0.1F,
            ItemTags.REPAIRS_NETHERITE_ARMOR, asset("ninja_netherite"));

    public static final ArmorMaterial SAMURAI_STEEL = new ArmorMaterial(
            33, defense(3, 5, 7, 2), 12, SoundEvents.ARMOR_EQUIP_IRON, 0.5F, 0.0F,
            ModTags.Items.REPAIRS_STEEL_ARMOR, asset("samurai_steel"));

    public static final ArmorMaterial SAMURAI_NETHERITE = new ArmorMaterial(
            37, defense(3, 6, 8, 3), 25, SoundEvents.ARMOR_EQUIP_NETHERITE, 3.0F, 0.1F,
            ItemTags.REPAIRS_NETHERITE_ARMOR, asset("samurai_netherite"));

    public static final ArmorMaterial SAMURAI_RONIN = new ArmorMaterial(
            26, defense(2, 5, 6, 2), 12, SoundEvents.ARMOR_EQUIP_IRON, 0.5F, 0.0F,
            ModTags.Items.REPAIRS_STEEL_ARMOR, asset("samurai_steel"));

    public static final ArmorMaterial SAMURAI_GHOST = new ArmorMaterial(
            43, defense(5, 8, 10, 5), 35, SoundEvents.ARMOR_EQUIP_NETHERITE, 4.0F, 0.2F,
            ItemTags.REPAIRS_NETHERITE_ARMOR, asset("samurai_netherite"));

    public static final ArmorMaterial SAMURAI_RAIJIN = new ArmorMaterial(
            0, defense(5, 8, 10, 5), 30, SoundEvents.ARMOR_EQUIP_NETHERITE, 4.5F, 0.25F,
            ModTags.Items.REPAIRS_RAIJIN_ARMOR, asset("samurai_netherite"));

    public static final ArmorMaterial STRAW = new ArmorMaterial(
            15, defense(1, 1, 1, 1), 7, SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F,
            ModTags.Items.REPAIRS_STRAW_ARMOR, asset("straw"));

    public static final ArmorMaterial CLOTH = new ArmorMaterial(
            26, defense(1, 2, 3, 1), 12, SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F,
            ModTags.Items.REPAIRS_CLOTH_ARMOR, asset("cloth"));

    public static Item.Properties unbreakableArmor(Item.Properties properties, ArmorMaterial material, ArmorType type) {
        return properties
                .attributes(material.createAttributes(type))
                .component(DataComponents.EQUIPPABLE, Equippable.builder(type.getSlot())
                        .setEquipSound(material.equipSound())
                        .setAsset(material.assetId())
                        .build());
    }

    private static Map<ArmorType, Integer> defense(int boots, int leggings, int chestplate, int helmet) {
        Map<ArmorType, Integer> map = new EnumMap<>(ArmorType.class);
        map.put(ArmorType.BOOTS, boots);
        map.put(ArmorType.LEGGINGS, leggings);
        map.put(ArmorType.CHESTPLATE, chestplate);
        map.put(ArmorType.HELMET, helmet);
        return map;
    }

    private static ResourceKey<EquipmentAsset> asset(String name) {
        return ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID, name));
    }
}
