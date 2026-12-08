package net.veroxuniverse.samurai_dynasty.client.projectiles;

import mod.azure.azurelib.animation.controller.AzAnimationController;
import mod.azure.azurelib.animation.controller.AzAnimationControllerContainer;
import mod.azure.azurelib.animation.impl.AzEntityAnimator;
import net.minecraft.resources.Identifier;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.entity.custom.ThrownShurikenEntity;
import org.jetbrains.annotations.NotNull;

public class ThrownShurikenAnimator extends AzEntityAnimator<ThrownShurikenEntity> {
    private static final Identifier ANIMATIONS = Identifier.fromNamespaceAndPath(
            SamuraiDynastyMod.MOD_ID,
            "animations/empty.animation.json"
    );

    @Override
    public void registerControllers(AzAnimationControllerContainer<ThrownShurikenEntity> animationControllerContainer) {
        animationControllerContainer.add(
                AzAnimationController.builder(this, "base_controller")
                        .build()
        );
    }

    @Override
    public @NotNull Identifier getAnimationLocation(ThrownShurikenEntity animatable) {
        return ANIMATIONS;
    }
}
