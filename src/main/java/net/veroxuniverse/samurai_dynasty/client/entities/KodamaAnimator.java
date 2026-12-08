package net.veroxuniverse.samurai_dynasty.client.entities;

import mod.azure.azurelib.animation.controller.AzAnimationController;
import mod.azure.azurelib.animation.controller.AzAnimationControllerContainer;
import mod.azure.azurelib.animation.impl.AzEntityAnimator;
import net.minecraft.resources.Identifier;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.entity.custom.KodamaEntity;
import org.jetbrains.annotations.NotNull;

public class KodamaAnimator extends AzEntityAnimator<KodamaEntity> {
    private static final Identifier ANIMATIONS = Identifier.fromNamespaceAndPath(
            SamuraiDynastyMod.MOD_ID,
            "animations/kodama.animation.json"
    );

    @Override
    public void registerControllers(AzAnimationControllerContainer<KodamaEntity> container) {
        container.add(AzAnimationController.builder(this, "base_controller").build());
        container.add(AzAnimationController.builder(this, "head_controller").build());
    }

    @Override
    public @NotNull Identifier getAnimationLocation(KodamaEntity animatable) {
        return ANIMATIONS;
    }
}
