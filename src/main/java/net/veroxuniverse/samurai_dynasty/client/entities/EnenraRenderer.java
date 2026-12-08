package net.veroxuniverse.samurai_dynasty.client.entities;

import mod.azure.azurelib.render.entity.AzEntityRenderer;
import mod.azure.azurelib.render.entity.AzEntityRendererConfig;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.entity.custom.EnenraEntity;

public class EnenraRenderer extends AzEntityRenderer<EnenraEntity> {
    private static final Identifier GEO = Identifier.fromNamespaceAndPath(
            SamuraiDynastyMod.MOD_ID,
            "geo/enenra.geo.json"
    );

    private static final Identifier TEX = Identifier.fromNamespaceAndPath(
            SamuraiDynastyMod.MOD_ID,
            "textures/entity/enenra.png"
    );

    public EnenraRenderer(EntityRendererProvider.Context context) {
        super(
                AzEntityRendererConfig.<EnenraEntity>builder(GEO, TEX)
                        .setAnimatorProvider(EnenraAnimator::new)
                        .setRenderType(RenderType.entityCutoutNoCull(TEX))
                        .setShadowRadius(0.3f)
                        .build(),
                context
        );
    }
}