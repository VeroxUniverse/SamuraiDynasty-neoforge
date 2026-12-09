package net.veroxuniverse.samurai_dynasty.mixin;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.LoomScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.LoomMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BannerPatternLayers;
import net.veroxuniverse.samurai_dynasty.client.armors.kimono.KimonoLoomPreview;
import net.veroxuniverse.samurai_dynasty.item.armor.KimonoArmorItem;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = LoomScreen.class, remap = false)
public abstract class LoomScreenMixin extends AbstractContainerScreen<LoomMenu> {

    @Shadow
    @Nullable
    private BannerPatternLayers resultBannerPatterns;

    @Shadow
    private boolean hasMaxPatterns;

    @Unique
    private ItemStack samurai_dynasty$kimonoPreview = ItemStack.EMPTY;

    protected LoomScreenMixin(LoomMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }

    @Inject(method = "containerChanged", at = @At("TAIL"))
    private void samurai_dynasty$captureKimono(CallbackInfo ci) {
        ItemStack result = this.menu.getResultSlot().getItem();
        ItemStack input = this.menu.getBannerSlot().getItem();
        if (result.getItem() instanceof KimonoArmorItem) {
            this.samurai_dynasty$kimonoPreview = result.copy();
            this.resultBannerPatterns = null;
        } else if (input.getItem() instanceof KimonoArmorItem) {
            this.samurai_dynasty$kimonoPreview = input.copy();
            this.resultBannerPatterns = null;
        } else {
            this.samurai_dynasty$kimonoPreview = ItemStack.EMPTY;
        }
    }

    @Inject(method = "extractBackground", at = @At("TAIL"))
    private void samurai_dynasty$renderKimono(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
        if (!this.samurai_dynasty$kimonoPreview.isEmpty() && !this.hasMaxPatterns) {
            KimonoLoomPreview.render(guiGraphics, this.leftPos, this.topPos, this.samurai_dynasty$kimonoPreview);
        }
    }
}
