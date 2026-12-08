package net.veroxuniverse.samurai_dynasty.client.entities;

import mod.azure.azurelib.render.entity.AzEntityRenderer;
import mod.azure.azurelib.render.entity.AzEntityRendererConfig;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.entity.custom.OniEntity;

public class OniRenderer extends AzEntityRenderer<OniEntity> {
    private static final Identifier GEO = Identifier.fromNamespaceAndPath(
            SamuraiDynastyMod.MOD_ID,
            "geo/oni.geo.json"
    );

    private static final Identifier TEX = Identifier.fromNamespaceAndPath(
            SamuraiDynastyMod.MOD_ID,
            "textures/entity/oni.png"
    );

    public OniRenderer(EntityRendererProvider.Context context) {
        super(
                AzEntityRendererConfig.<OniEntity>builder(GEO, TEX)
                        .setAnimatorProvider(OniAnimator::new)
                        .setRenderType(RenderType.entityCutoutNoCull(TEX))
                        .addRenderLayer(new HeldItemBoneLayer<>("item", "item2", 1.6F))
                        .setShadowRadius(0.8f)
                        .build(),
                context
        );
    }
}
