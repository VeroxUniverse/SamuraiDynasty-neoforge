package net.veroxuniverse.samurai_dynasty.curios.layers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.veroxuniverse.samurai_dynasty.curios.model.MaskModel;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.client.ICurioRenderer;

import java.util.function.Function;

public class MaskCurioRenderer implements ICurioRenderer {

    private final MaskModel<LivingEntity> model;
    private final ResourceLocation texture;
    private final float yOffset;

    public MaskCurioRenderer(Function<ModelPart, MaskModel<LivingEntity>> modelFactory, ModelLayerLocation layer,
                             ResourceLocation texture, float yOffset) {
        this.model = modelFactory.apply(Minecraft.getInstance().getEntityModels().bakeLayer(layer));
        this.texture = texture;
        this.yOffset = yOffset;
    }

    @Override
    public <T extends LivingEntity, M extends EntityModel<T>> void render(ItemStack stack, SlotContext slotContext, PoseStack poseStack,
                                                                          RenderLayerParent<T, M> renderLayerParent, MultiBufferSource buffer,
                                                                          int light, float limbSwing, float limbSwingAmount, float partialTicks,
                                                                          float ageInTicks, float netHeadYaw, float headPitch) {
        poseStack.pushPose();
        poseStack.translate(0.0F, this.yOffset, 0.0F);
        ICurioRenderer.followHeadRotations(slotContext.entity(), this.model.maskRoot());
        VertexConsumer consumer = ItemRenderer.getArmorFoilBuffer(buffer, RenderType.armorCutoutNoCull(this.texture), stack.hasFoil());
        this.model.renderMask(poseStack, consumer, light, OverlayTexture.NO_OVERLAY);
        poseStack.popPose();
    }
}
