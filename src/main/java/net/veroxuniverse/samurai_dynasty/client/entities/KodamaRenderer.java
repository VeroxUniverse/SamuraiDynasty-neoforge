package net.veroxuniverse.samurai_dynasty.client.entities;

import mod.azure.azurelib.render.entity.AzEntityRenderer;
import mod.azure.azurelib.render.entity.AzEntityRendererConfig;
import mod.azure.azurelib.render.layer.AzAutoGlowingLayer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.entity.custom.KodamaEntity;

public class KodamaRenderer extends AzEntityRenderer<KodamaEntity> {
    private static final Identifier GEO = Identifier.fromNamespaceAndPath(
            SamuraiDynastyMod.MOD_ID,
            "geo/kodama.geo.json"
    );

    private static final Identifier TEX = Identifier.fromNamespaceAndPath(
            SamuraiDynastyMod.MOD_ID,
            "textures/entity/kodama.png"
    );

    public KodamaRenderer(EntityRendererProvider.Context context) {
        super(
                AzEntityRendererConfig.<KodamaEntity>builder(GEO, TEX)
                        .setAnimatorProvider(KodamaAnimator::new)
                        .setRenderType(RenderType.entityCutoutNoCull(TEX))
                        .addRenderLayer(new AzAutoGlowingLayer<>())
                        .setShadowRadius(0.25f)
                        .build(),
                context
        );
    }
}
