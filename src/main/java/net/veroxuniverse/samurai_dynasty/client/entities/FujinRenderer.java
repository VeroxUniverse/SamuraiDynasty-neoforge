package net.veroxuniverse.samurai_dynasty.client.entities;

import mod.azure.azurelib.render.entity.AzEntityRenderer;
import mod.azure.azurelib.render.entity.AzEntityRendererConfig;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.entity.custom.FujinEntity;

public class FujinRenderer extends AzEntityRenderer<FujinEntity> {
    private static final Identifier GEO = Identifier.fromNamespaceAndPath(
            SamuraiDynastyMod.MOD_ID,
            "geo/fujin.geo.json"
    );

    private static final Identifier TEX = Identifier.fromNamespaceAndPath(
            SamuraiDynastyMod.MOD_ID,
            "textures/entity/fujin.png"
    );

    public FujinRenderer(EntityRendererProvider.Context context) {
        super(
                AzEntityRendererConfig.<FujinEntity>builder(GEO, TEX)
                        .setAnimatorProvider(FujinAnimator::new)
                        .setShadowRadius(0.8f)
                        .build(),
                context
        );
    }
}