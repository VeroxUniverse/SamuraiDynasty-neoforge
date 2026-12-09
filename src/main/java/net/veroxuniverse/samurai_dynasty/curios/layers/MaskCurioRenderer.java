package net.veroxuniverse.samurai_dynasty.curios.layers;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.veroxuniverse.samurai_dynasty.curios.model.MaskModel;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.client.ICurioRenderer;

import java.util.function.Function;

public class MaskCurioRenderer implements ICurioRenderer {

    private final MaskModel model;
    private final Identifier texture;
    private final float yOffset;

    public MaskCurioRenderer(Function<ModelPart, MaskModel> modelFactory, ModelLayerLocation layer,
                             Identifier texture, float yOffset) {
        this.model = modelFactory.apply(Minecraft.getInstance().getEntityModels().bakeLayer(layer));
        this.texture = texture;
        this.yOffset = yOffset;
    }

    @Override
    public <S extends LivingEntityRenderState, M extends EntityModel<? super S>> void render(
            ItemStack stack, SlotContext slotContext, PoseStack poseStack, SubmitNodeCollector submitNodeCollector,
            int packedLight, S renderState, RenderLayerParent<S, M> renderLayerParent,
            EntityRendererProvider.Context context, float yRotation, float xRotation) {
        if (!(renderState instanceof HumanoidRenderState humanoidState)) {
            return;
        }
        poseStack.pushPose();
        poseStack.translate(0.0F, this.yOffset, 0.0F);
        RenderType renderType = stack.hasFoil()
                ? RenderTypes.armorCutoutNoCullGlint(this.texture)
                : RenderTypes.armorCutoutNoCull(this.texture);
        submitNodeCollector.submitModel(this.model, humanoidState, poseStack, renderType, packedLight,
                OverlayTexture.NO_OVERLAY, -1, null, renderState.outlineColor);
        poseStack.popPose();
    }
}
