package net.veroxuniverse.samurai_dynasty.client.weapons.special;

import mod.azure.azurelib.render.item.AzItemRenderer;
import mod.azure.azurelib.render.item.AzItemRendererConfig;
import mod.azure.azurelib.render.layer.AzAutoGlowingLayer;
import net.minecraft.resources.Identifier;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;

public class SpecialWeaponItemRenderer extends AzItemRenderer {

    public SpecialWeaponItemRenderer(String geoName, String textureName) {
        super(
                AzItemRendererConfig.builder(
                                Identifier.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID, "geo/" + geoName + ".geo.json"),
                                Identifier.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID, "textures/weapon/" + textureName + ".png"))
                        .addRenderLayer(new AzAutoGlowingLayer<>())
                        .build()
        );
    }
}
