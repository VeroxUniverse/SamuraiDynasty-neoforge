package net.veroxuniverse.samurai_dynasty.mixin;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.LoomMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.veroxuniverse.samurai_dynasty.item.armor.KimonoArmorItem;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = LoomMenu.class, remap = false)
public abstract class LoomMenuMixin extends AbstractContainerMenu {

    private static final int FIRST_INVENTORY_SLOT = 4;

    @Shadow
    @Final
    Slot bannerSlot;

    protected LoomMenuMixin(MenuType<?> menuType, int containerId) {
        super(menuType, containerId);
    }

    @Inject(method = "quickMoveStack", at = @At("HEAD"), cancellable = true)
    private void samurai_dynasty$quickMoveKimono(Player player, int index, CallbackInfoReturnable<ItemStack> cir) {
        if (index < FIRST_INVENTORY_SLOT || index >= this.slots.size()) {
            return;
        }
        Slot slot = this.slots.get(index);
        if (!slot.hasItem() || !(slot.getItem().getItem() instanceof KimonoArmorItem) || this.bannerSlot.hasItem()) {
            return;
        }
        ItemStack stack = slot.getItem();
        ItemStack original = stack.copy();
        if (!this.moveItemStackTo(stack, this.bannerSlot.index, this.bannerSlot.index + 1, false)) {
            cir.setReturnValue(ItemStack.EMPTY);
            return;
        }
        if (stack.isEmpty()) {
            slot.setByPlayer(ItemStack.EMPTY);
        } else {
            slot.setChanged();
        }
        slot.onTake(player, stack);
        cir.setReturnValue(original);
    }
}
