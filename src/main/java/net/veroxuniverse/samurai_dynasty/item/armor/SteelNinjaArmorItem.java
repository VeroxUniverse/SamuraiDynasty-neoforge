package net.veroxuniverse.samurai_dynasty.item.armor;

import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.veroxuniverse.samurai_dynasty.item.armor.lib.DyeableClothArmor;
import net.veroxuniverse.samurai_dynasty.item.armor.lib.SamuraiArmorItem;

public class SteelNinjaArmorItem extends SamuraiArmorItem implements DyeableClothArmor {
    public SteelNinjaArmorItem(ArmorMaterial material, ArmorType type, Properties properties) {
        super(material, type, properties);
    }
}
