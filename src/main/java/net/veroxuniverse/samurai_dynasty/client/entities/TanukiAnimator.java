package net.veroxuniverse.samurai_dynasty.client.entities;

import mod.azure.azurelib.animation.controller.AzAnimationController;
import mod.azure.azurelib.animation.controller.AzAnimationControllerContainer;
import mod.azure.azurelib.animation.impl.AzEntityAnimator;
import net.minecraft.resources.Identifier;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.entity.custom.TanukiEntity;
import org.jetbrains.annotations.NotNull;

public class TanukiAnimator extends AzEntityAnimator<TanukiEntity> {
    private static final Identifier ANIMATIONS = Identifier.fromNamespaceAndPath(
            SamuraiDynastyMod.MOD_ID,
            "animations/tanuki.animation.json"
    );

    @Override
    public void registerControllers(AzAnimationControllerContainer<TanukiEntity> animationControllerContainer) {
        animationControllerContainer.add(
                AzAnimationController.builder(this, "base_controller")
                        .build()
        );
        animationControllerContainer.add(
                AzAnimationController.builder(this, "attack_controller")
                        .build()
        );
    }

    @Override
    public @NotNull Identifier getAnimationLocation(TanukiEntity animatable) {
        return ANIMATIONS;
    }
}
