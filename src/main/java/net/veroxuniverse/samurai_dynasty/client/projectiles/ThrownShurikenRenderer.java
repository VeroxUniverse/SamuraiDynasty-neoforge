package net.veroxuniverse.samurai_dynasty.client.projectiles;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import mod.azure.azurelib.render.entity.AzEntityRenderState;
import mod.azure.azurelib.render.entity.AzEntityRenderer;
import mod.azure.azurelib.render.entity.AzEntityRendererConfig;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.resources.Identifier;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.entity.custom.ThrownShurikenEntity;

public class ThrownShurikenRenderer extends AzEntityRenderer<ThrownShurikenEntity> {
    private static final Identifier GEO = Identifier.fromNamespaceAndPath(
            SamuraiDynastyMod.MOD_ID,
            "geo/shuriken.geo.json"
    );

    private static final Identifier TEX = Identifier.fromNamespaceAndPath(
            SamuraiDynastyMod.MOD_ID,
            "textures/entity/shuriken.png"
    );

    public ThrownShurikenRenderer(EntityRendererProvider.Context context) {
        super(
                AzEntityRendererConfig.<ThrownShurikenEntity>builder(GEO, TEX)
                        .setAnimatorProvider(ThrownShurikenAnimator::new)
                        .setShadowRadius(0.25f)
                        .build(),
                context
        );
    }

    @Override
    public AzEntityRenderState createRenderState() {
        return new ThrownShurikenRenderState();
    }

    @Override
    public void extractRenderState(ThrownShurikenEntity entity, AzEntityRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        if (state instanceof ThrownShurikenRenderState shurikenState) {
            shurikenState.entityYRot = entity.getYRot();
            shurikenState.entityXRot = entity.getXRot();
        }
    }

    @Override
    public void submit(AzEntityRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        poseStack.pushPose();

        if (state instanceof ThrownShurikenRenderState shurikenState) {
            poseStack.rotate(Axis.YP.rotationDegrees(shurikenState.entityYRot));
            poseStack.rotate(Axis.XP.rotationDegrees(shurikenState.entityXRot + 90.0F));
        }

        poseStack.rotate(Axis.ZP.rotationDegrees(90.0F));

        super.submit(state, poseStack, submitNodeCollector, camera);
        poseStack.popPose();
    }
}
