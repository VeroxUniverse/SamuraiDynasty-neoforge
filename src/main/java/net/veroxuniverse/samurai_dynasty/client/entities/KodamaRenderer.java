package net.veroxuniverse.samurai_dynasty.client.entities;

import mod.azure.azurelib.common.render.entity.AzEntityRenderer;
import mod.azure.azurelib.common.render.entity.AzEntityRendererConfig;
import mod.azure.azurelib.common.render.layer.AzAutoGlowingLayer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.entity.custom.KodamaEntity;

public class KodamaRenderer extends AzEntityRenderer<KodamaEntity> {
    private static final ResourceLocation GEO = ResourceLocation.fromNamespaceAndPath(
            SamuraiDynastyMod.MOD_ID,
            "geo/kodama.geo.json"
    );

    private static final ResourceLocation TEX = ResourceLocation.fromNamespaceAndPath(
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
