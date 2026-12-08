package net.veroxuniverse.samurai_dynasty.item.armor;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.veroxuniverse.samurai_dynasty.item.armor.lib.SamuraiArmorItem;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

public class RaijinSamuraiArmorItem extends SamuraiArmorItem {

    public RaijinSamuraiArmorItem(ArmorMaterial material, ArmorType type, Properties properties) {
        super(material, type, properties.rarity(Rarity.EPIC).fireResistant().stacksTo(1));
    }

    @Override
    public boolean isDamageable(ItemStack stack) {
        return false;
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, @NotNull TooltipContext context, @NotNull TooltipDisplay display, @NotNull Consumer<Component> tooltip, @NotNull TooltipFlag flag) {
        tooltip.accept(Component.translatable("tooltip.samurai_dynasty.raijin_set.title").withStyle(ChatFormatting.GOLD));
        tooltip.accept(Component.literal(" ").append(Component.translatable("tooltip.samurai_dynasty.raijin_set.cloud",
                Component.keybind("key.samurai_dynasty.raijin_cloud"))).withStyle(ChatFormatting.GRAY));
        tooltip.accept(Component.literal(" ").append(Component.translatable("tooltip.samurai_dynasty.raijin_set.controls"))
                .withStyle(ChatFormatting.DARK_GRAY));
        super.appendHoverText(stack, context, display, tooltip, flag);
    }
}
