package net.veroxuniverse.samurai_dynasty.client.entities;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.veroxuniverse.samurai_dynasty.entity.custom.TwoTailedFox;

public class TwoTailedHeldItemLayer extends RenderLayer<TwoTailedFox, TwoTailedFoxModel<TwoTailedFox>> {

    private final ItemInHandRenderer itemInHandRenderer;

    public TwoTailedHeldItemLayer(RenderLayerParent<TwoTailedFox, TwoTailedFoxModel<TwoTailedFox>> renderer,
                                  ItemInHandRenderer itemInHandRenderer) {
        super(renderer);
        this.itemInHandRenderer = itemInHandRenderer;
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight, TwoTailedFox entity,
                       float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks,
                       float netHeadYaw, float headPitch) {
        ItemStack stack = entity.getItemBySlot(EquipmentSlot.MAINHAND);
        if (stack.isEmpty()) {
            return;
        }

        boolean sleeping = entity.isSleeping();
        boolean baby = entity.isBaby();
        poseStack.pushPose();

        if (baby) {
            poseStack.scale(0.75F, 0.75F, 0.75F);
            poseStack.translate(0.0F, 0.5F, 0.209375F);
        }

        TwoTailedFoxModel<TwoTailedFox> model = this.getParentModel();
        poseStack.translate(model.head.x / 16.0F, model.head.y / 16.0F, model.head.z / 16.0F);
        poseStack.mulPose(Axis.ZP.rotation(entity.getHeadRollAngle(partialTicks)));
        poseStack.mulPose(Axis.YP.rotationDegrees(netHeadYaw));
        poseStack.mulPose(Axis.XP.rotationDegrees(headPitch));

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

        poseStack.mulPose(Axis.XP.rotationDegrees(90.0F));
        if (sleeping) {
            poseStack.mulPose(Axis.ZP.rotationDegrees(90.0F));
        }

        this.itemInHandRenderer.renderItem(entity, stack, ItemDisplayContext.GROUND, false, poseStack, buffer, packedLight);
        poseStack.popPose();
    }
}
