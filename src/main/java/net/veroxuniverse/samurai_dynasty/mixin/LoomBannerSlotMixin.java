package net.veroxuniverse.samurai_dynasty.mixin;

import net.minecraft.world.item.ItemStack;
import net.veroxuniverse.samurai_dynasty.item.armor.KimonoArmorItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(targets = "net.minecraft.world.inventory.LoomMenu$3", remap = false)
public class LoomBannerSlotMixin {

    @Inject(method = "mayPlace(Lnet/minecraft/world/item/ItemStack;)Z", at = @At("HEAD"), cancellable = true)
    private void samurai_dynasty$allowKimono(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (stack.getItem() instanceof KimonoArmorItem) {
            cir.setReturnValue(true);
        }
    }
}
