package net.veroxuniverse.samurai_dynasty.item.armor;

import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.block.entity.BannerPatternLayers;
import net.veroxuniverse.samurai_dynasty.item.armor.lib.DyeableClothArmor;
import net.veroxuniverse.samurai_dynasty.item.armor.lib.SamuraiArmorItem;

import java.util.List;

public class KimonoArmorItem extends SamuraiArmorItem implements DyeableClothArmor {

    public KimonoArmorItem(Holder<ArmorMaterial> holder, Type type, Properties properties) {
        super(holder, type, properties);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);
        BannerPatternLayers patterns = stack.getOrDefault(DataComponents.BANNER_PATTERNS, BannerPatternLayers.EMPTY);
        for (BannerPatternLayers.Layer layer : patterns.layers()) {
            tooltip.add(layer.description().withStyle(ChatFormatting.GRAY));
        }
    }
}
