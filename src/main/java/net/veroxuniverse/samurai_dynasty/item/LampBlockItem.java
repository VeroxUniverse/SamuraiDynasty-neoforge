package net.veroxuniverse.samurai_dynasty.item;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.block.Block;

import java.util.function.Consumer;

public class LampBlockItem extends BlockItem {

    public LampBlockItem(Block block, Properties properties) {
        super(block, properties);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display, Consumer<Component> tooltip, TooltipFlag flag) {
        if (Minecraft.getInstance().hasShiftDown()) {
            tooltip.accept(Component.translatable("info.samurai_dynasty.summary.text"));
            tooltip.accept(Component.literal(""));
            tooltip.accept(Component.translatable("info.samurai_dynasty.summary.lamp"));
            tooltip.accept(Component.translatable("info.samurai_dynasty.summary.flame_toggle"));

        } else {
            tooltip.accept(Component.translatable("info.samurai_dynasty.summary.text"));
        }
    }
}
