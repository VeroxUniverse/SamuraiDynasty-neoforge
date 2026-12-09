package net.veroxuniverse.samurai_dynasty.client.entities;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;

public class TwoTailedHeldItemLayer extends RenderLayer<TwoTailedRenderState, TwoTailedFoxModel> {

    public TwoTailedHeldItemLayer(RenderLayerParent<TwoTailedRenderState, TwoTailedFoxModel> renderer) {
        super(renderer);
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, TwoTailedRenderState state,
                       float netHeadYaw, float headPitch) {
        ItemStackRenderState item = state.heldItem;
        if (item.isEmpty()) {
            return;
        }

        boolean sleeping = state.isSleeping;
        boolean baby = state.isBaby;
        poseStack.pushPose();

        if (baby) {
            poseStack.scale(0.75F, 0.75F, 0.75F);
            poseStack.translate(0.0F, 0.5F, 0.209375F);
        }

        TwoTailedFoxModel model = this.getParentModel();
        poseStack.translate(model.headX / 16.0F, model.headY / 16.0F, model.headZ / 16.0F);
        poseStack.rotate(Axis.ZP.rotation(state.headRollAngle));
        poseStack.rotate(Axis.YP.rotationDegrees(netHeadYaw));
        poseStack.rotate(Axis.XP.rotationDegrees(headPitch));

        if (baby) {
            if (sleeping) {
                poseStack.translate(0.4F, 0.26F, 0.15F);
            } else {
                poseStack.translate(0.06F, 0.26F, -0.5F);
            }
        } else if (sleeping) {
            poseStack.translate(0.46F, 0.26F, 0.22F);
        } else {
            poseStack.translate(0.06F, 0.27F, -0.5F);
        }

        poseStack.rotate(Axis.XP.rotationDegrees(90.0F));
        if (sleeping) {
            poseStack.rotate(Axis.ZP.rotationDegrees(90.0F));
        }

        item.submit(poseStack, submitNodeCollector, lightCoords, OverlayTexture.NO_OVERLAY, state.outlineColor);
        poseStack.popPose();
    }
}
