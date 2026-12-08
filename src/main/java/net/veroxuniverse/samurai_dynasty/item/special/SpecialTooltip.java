package net.veroxuniverse.samurai_dynasty.item.special;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;

import java.util.function.Consumer;

public final class SpecialTooltip {

    private SpecialTooltip() {
    }

    public static void append(SpecialWeaponKind kind, Consumer<Component> tooltip) {
        tooltip.accept(Component.translatable("tooltip.samurai_dynasty.special_weapon.on_hit").withStyle(ChatFormatting.GOLD));
        tooltip.accept(Component.literal(" ").append(Component.translatable(kind.tooltipKey())).withStyle(ChatFormatting.GRAY));
    }
}
