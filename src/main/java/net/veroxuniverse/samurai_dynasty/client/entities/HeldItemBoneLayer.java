package net.veroxuniverse.samurai_dynasty.client.entities;

import com.mojang.math.Axis;
import mod.azure.azurelib.common.model.AzBone;
import mod.azure.azurelib.common.render.AzRendererPipelineContext;
import mod.azure.azurelib.common.render.layer.AzBlockAndItemLayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

import java.util.UUID;

public class HeldItemBoneLayer<T extends LivingEntity> extends AzBlockAndItemLayer<UUID, T> {

    private final String rightHandBone;
    private final String leftHandBone;
    private final float scale;

    public HeldItemBoneLayer(String rightHandBone, String leftHandBone, float scale) {
        this.rightHandBone = rightHandBone;
        this.leftHandBone = leftHandBone;
        this.scale = scale;
    }

    @Override
    public ItemStack itemStackForBone(AzBone bone, T entity) {
        ItemStack stack = null;
        if (bone.getName().equals(this.rightHandBone)) {
            stack = entity.getItemBySlot(EquipmentSlot.MAINHAND);
        } else if (bone.getName().equals(this.leftHandBone)) {
            stack = entity.getItemBySlot(EquipmentSlot.OFFHAND);
        }
        return stack == null || stack.isEmpty() ? null : stack;
    }

    @Override
    protected ItemDisplayContext getTransformTypeForStack(AzBone bone, ItemStack stack, T entity) {
        return bone.getName().equals(this.leftHandBone)
                ? ItemDisplayContext.THIRD_PERSON_LEFT_HAND
                : ItemDisplayContext.THIRD_PERSON_RIGHT_HAND;
    }

    @Override
    protected void renderItemForBone(AzRendererPipelineContext<UUID, T> context, AzBone bone, ItemStack stack, T entity) {
        context.poseStack().mulPose(Axis.XP.rotationDegrees(-90f));
        context.poseStack().translate(0.0D, 0.125D * this.scale, -0.0625D * this.scale);
        context.poseStack().scale(this.scale, this.scale, this.scale);
        super.renderItemForBone(context, bone, stack, entity);
    }
}
