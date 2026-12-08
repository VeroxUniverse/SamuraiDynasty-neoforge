package net.veroxuniverse.samurai_dynasty.curios.model;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;

public class OniFaceMaskModel<T extends LivingEntity> extends MaskModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
            ResourceLocation.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID, "oni_face_mask"), "main");

    public final ModelPart bipedHead;

    public OniFaceMaskModel(ModelPart root) {
        super(root);
        this.bipedHead = root.getChild("bipedHead");
    }

    @Override
    public ModelPart maskRoot() {
        return this.bipedHead;
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition root = meshdefinition.getRoot();

        PartDefinition bipedHead = root.addOrReplaceChild("bipedHead", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition armorHead = bipedHead.addOrReplaceChild("armorHead", CubeListBuilder.create()
                .texOffs(38, 10).addBox(-4.5F, -9.5F, -4.0F, 9.0F, 10.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(25, 21).addBox(-5.0F, -6.5F, -5.0F, 4.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(25, 21).addBox(1.0F, -6.5F, -5.0F, 4.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(0, 18).addBox(-1.5F, -10.5F, -4.9F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        armorHead.addOrReplaceChild("armorHead_r1", CubeListBuilder.create()
                .texOffs(44, 25).addBox(-5.0F, -3.2F, -4.5F, 10.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.2618F, 0.0F, 0.0F));
        armorHead.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(11, 26).addBox(-3.0F, -0.5F, -2.0F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(29, 26).addBox(-3.5F, -5.5F, -1.5F, 7.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.2618F, 0.0F, 0.0F));
        armorHead.addOrReplaceChild("left_horn", CubeListBuilder.create()
                .texOffs(8, 6).addBox(-1.0F, -2.0F, -4.0F, 2.0F, 3.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(15, 16).addBox(-1.0F, -6.0F, -4.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, -8.0F, -3.0F, -0.3927F, 0.7854F, 0.0F));
        armorHead.addOrReplaceChild("right_horn", CubeListBuilder.create()
                .texOffs(8, 6).addBox(-1.0F, -2.0F, -4.0F, 2.0F, 3.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(15, 16).addBox(-1.0F, -6.0F, -4.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -8.0F, -3.0F, -0.3927F, -0.7854F, 0.0F));
        PartDefinition nose = armorHead.addOrReplaceChild("nose", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -4.3F, -4.9F, -0.3927F, 0.0F, 0.0F));
        nose.addOrReplaceChild("nose_r1", CubeListBuilder.create()
                .texOffs(0, 28).addBox(-1.0F, -1.0F, 0.0F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

        addEmptyHumanoidParts(root);
        return LayerDefinition.create(meshdefinition, 64, 32);
    }
}
