package net.veroxuniverse.samurai_dynasty.item.armor;

import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.veroxuniverse.samurai_dynasty.item.armor.lib.DyeableClothArmor;
import net.veroxuniverse.samurai_dynasty.item.armor.lib.SamuraiArmorItem;

public class KimonoArmorItem extends SamuraiArmorItem implements DyeableClothArmor {

    public KimonoArmorItem(ArmorMaterial material, ArmorType type, Properties properties) {
        super(material, type, properties);
    }
}
