package net.veroxuniverse.samurai_dynasty.curios.model;

import com.google.common.collect.ImmutableList;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.world.entity.LivingEntity;

public abstract class MaskModel<T extends LivingEntity> extends HumanoidModel<T> {

    protected MaskModel(ModelPart root) {
        super(root);
    }

    public abstract ModelPart maskRoot();

    protected static void addEmptyHumanoidParts(PartDefinition root) {
        root.addOrReplaceChild("head", new CubeListBuilder(), PartPose.ZERO);
        root.addOrReplaceChild("hat", new CubeListBuilder(), PartPose.ZERO);
        root.addOrReplaceChild("body", new CubeListBuilder(), PartPose.ZERO);
        root.addOrReplaceChild("right_arm", new CubeListBuilder(), PartPose.ZERO);
        root.addOrReplaceChild("left_arm", new CubeListBuilder(), PartPose.ZERO);
        root.addOrReplaceChild("right_leg", new CubeListBuilder(), PartPose.ZERO);
        root.addOrReplaceChild("left_leg", new CubeListBuilder(), PartPose.ZERO);
    }

    public void renderMask(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay) {
        this.maskRoot().render(poseStack, buffer, packedLight, packedOverlay);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }

    @Override
    public void copyPropertiesTo(HumanoidModel<T> humanoidModel) {
        super.copyPropertiesTo(humanoidModel);
        this.maskRoot().copyFrom(humanoidModel.head);
    }

    @Override
    protected Iterable<ModelPart> headParts() {
        return ImmutableList.of(this.maskRoot());
    }

    @Override
    protected Iterable<ModelPart> bodyParts() {
        return ImmutableList.of();
    }
}
