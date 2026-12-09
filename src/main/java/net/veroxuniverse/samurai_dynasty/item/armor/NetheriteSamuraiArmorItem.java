package net.veroxuniverse.samurai_dynasty.item.armor;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.veroxuniverse.samurai_dynasty.item.armor.lib.SamuraiArmorItem;
import net.veroxuniverse.samurai_dynasty.registry.ArmorMaterialsRegistry;

public class NetheriteSamuraiArmorItem extends SamuraiArmorItem {


    private  ItemStack itemStack;

    public NetheriteSamuraiArmorItem(ArmorMaterial material, ArmorType type, Properties properties) {
        super(material, type, properties);
    }

    @Override
    public boolean makesPiglinsNeutral(ItemStack stack, LivingEntity wearer) {
        return this.material == ArmorMaterialsRegistry.SAMURAI_STEEL;
    }

    public String getColorNameFromRGB(int rgbValue) {
        for (DyeColor color : DyeColor.values()) {
            if (color.getTextureDiffuseColor() == rgbValue) {
                return color.getName().toLowerCase();
            }
        }
        return DyeColor.RED.getName().toLowerCase();
    }

    public static int getColor(ItemStack stack)
    {
        var color = stack.get(DataComponents.BASE_COLOR);
        return color != null ? color.getTextureDiffuseColor() : DyeColor.GRAY.getTextureDiffuseColor();
    }

    public ItemStack getItemStack() {
        if (this.itemStack == null) {
            this.itemStack = new ItemStack(this);
        }
        return this.itemStack;
    }

}