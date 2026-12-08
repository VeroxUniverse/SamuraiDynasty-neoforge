package net.veroxuniverse.samurai_dynasty.client.weapons.special;

import mod.azure.azurelib.common.render.item.AzItemRenderer;
import mod.azure.azurelib.common.render.item.AzItemRendererConfig;
import mod.azure.azurelib.common.render.layer.AzAutoGlowingLayer;
import net.minecraft.resources.ResourceLocation;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;

public class SpecialWeaponItemRenderer extends AzItemRenderer {

    public SpecialWeaponItemRenderer(String geoName, String textureName) {
        super(
                AzItemRendererConfig.builder(
                                ResourceLocation.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID, "geo/" + geoName + ".geo.json"),
                                ResourceLocation.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID, "textures/weapon/" + textureName + ".png"))
                        .addRenderLayer(new AzAutoGlowingLayer<>())
                        .build()
        );
    }
}
