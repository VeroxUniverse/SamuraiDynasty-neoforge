package net.veroxuniverse.samurai_dynasty.item.armor.lib;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;

public class SamuraiArmorItem extends Item {

    protected final ArmorMaterial material;
    protected final ArmorType type;

    public SamuraiArmorItem(ArmorMaterial pMaterial, ArmorType pType, Properties pProperties) {
        super(pProperties);
        this.material = pMaterial;
        this.type = pType;
    }

    @Override
    public boolean canWalkOnPowderedSnow(ItemStack stack, LivingEntity wearer) {
        return true;
    }

    public ArmorMaterial getMaterial() {
        return this.material;
    }

    public ArmorType getType() {
        return this.type;
    }

}
