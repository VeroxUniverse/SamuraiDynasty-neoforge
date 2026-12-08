package net.veroxuniverse.samurai_dynasty.item.armor;

import net.minecraft.core.Holder;
import net.minecraft.world.item.ArmorMaterial;
import net.veroxuniverse.samurai_dynasty.item.armor.lib.DyeableClothArmor;
import net.veroxuniverse.samurai_dynasty.item.armor.lib.SamuraiArmorItem;

public class SteelNinjaArmorItem extends SamuraiArmorItem implements DyeableClothArmor {
    public SteelNinjaArmorItem(Holder<ArmorMaterial> holder, Type type, Properties properties) {
        super(holder, type, properties);
    }
}
