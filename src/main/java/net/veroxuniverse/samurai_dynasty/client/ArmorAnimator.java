package net.veroxuniverse.samurai_dynasty.client;

import mod.azure.azurelib.animation.controller.AzAnimationController;
import mod.azure.azurelib.animation.controller.AzAnimationControllerContainer;
import mod.azure.azurelib.animation.impl.AzItemAnimator;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import org.jetbrains.annotations.NotNull;

public class ArmorAnimator extends AzItemAnimator {

    private static final Identifier ANIMATIONS = Identifier.fromNamespaceAndPath(
            SamuraiDynastyMod.MOD_ID,
            "animations/empty.animation.json");

    @Override
    public void registerControllers(AzAnimationControllerContainer<ItemStack> animationControllerContainer) {
        animationControllerContainer.add(
                AzAnimationController.builder(this, "base_controller")
                        .build()
        );
    }
    @Override
    public @NotNull Identifier getAnimationLocation(ItemStack animatable) {
        return ANIMATIONS;
    }
}
