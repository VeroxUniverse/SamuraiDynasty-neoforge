package net.veroxuniverse.samurai_dynasty.client.entities;

import mod.azure.azurelib.render.entity.AzEntityRenderer;
import mod.azure.azurelib.render.entity.AzEntityRendererConfig;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.entity.custom.TenguEntity;

public class TenguRenderer extends AzEntityRenderer<TenguEntity> {
    private static final Identifier GEO = Identifier.fromNamespaceAndPath(
            SamuraiDynastyMod.MOD_ID, "geo/tengu.geo.json");

    private static final Identifier TEX = Identifier.fromNamespaceAndPath(
            SamuraiDynastyMod.MOD_ID, "textures/entity/tengu.png");

    public TenguRenderer(EntityRendererProvider.Context context) {
        super(
                AzEntityRendererConfig.<TenguEntity>builder(GEO, TEX)
                        .setAnimatorProvider(TenguAnimator::new)
                        .setRenderType(RenderType.entityCutoutNoCull(TEX))
                        .addRenderLayer(new HeldItemBoneLayer<>("right_hand", "left_hand", 1.0F))
                        .setShadowRadius(0.6f)
                        .build(),
                context
        );
    }
}
