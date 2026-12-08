package net.veroxuniverse.samurai_dynasty.client.entities;

import mod.azure.azurelib.common.animation.controller.AzAnimationController;
import mod.azure.azurelib.common.animation.controller.AzAnimationControllerContainer;
import mod.azure.azurelib.common.animation.impl.AzEntityAnimator;
import net.minecraft.resources.ResourceLocation;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.entity.custom.KodamaEntity;
import org.jetbrains.annotations.NotNull;

public class KodamaAnimator extends AzEntityAnimator<KodamaEntity> {
    private static final ResourceLocation ANIMATIONS = ResourceLocation.fromNamespaceAndPath(
            SamuraiDynastyMod.MOD_ID,
            "animations/kodama.animation.json"
    );

    @Override
    public void registerControllers(AzAnimationControllerContainer<KodamaEntity> container) {
        container.add(AzAnimationController.builder(this, "base_controller").build());
        container.add(AzAnimationController.builder(this, "head_controller").build());
    }

    @Override
    public @NotNull ResourceLocation getAnimationLocation(KodamaEntity animatable) {
        return ANIMATIONS;
    }
}
