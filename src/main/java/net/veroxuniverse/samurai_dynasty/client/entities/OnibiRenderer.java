package net.veroxuniverse.samurai_dynasty.client.entities;

import mod.azure.azurelib.render.entity.AzEntityRenderer;
import mod.azure.azurelib.render.entity.AzEntityRendererConfig;
import mod.azure.azurelib.render.layer.AzAutoGlowingLayer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.entity.custom.OnibiEntity;

public class OnibiRenderer extends AzEntityRenderer<OnibiEntity> {
    private static final Identifier GEO = Identifier.fromNamespaceAndPath(
            SamuraiDynastyMod.MOD_ID,
            "geo/spirit.geo.json"
    );

    private static final Identifier TEX = Identifier.fromNamespaceAndPath(
            SamuraiDynastyMod.MOD_ID,
            "textures/entity/spirit.png"
    );

    public OnibiRenderer(EntityRendererProvider.Context context) {
        super(
                AzEntityRendererConfig.<OnibiEntity>builder(GEO, TEX)
                        .setAnimatorProvider(OnibiAnimator::new)
                        .addRenderLayer(new AzAutoGlowingLayer<>())
                        .setShadowRadius(0.1f)
                        .build(),
                context
        );
    }
}