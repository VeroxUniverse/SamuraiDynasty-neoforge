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

public class OniMaskModel<T extends LivingEntity> extends MaskModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
            ResourceLocation.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID, "oni_mask"), "main");

    public final ModelPart bipedArmorHead;

    public OniMaskModel(ModelPart root) {
        super(root);
        this.bipedArmorHead = root.getChild("bipedArmorHead");
    }

    @Override
    public ModelPart maskRoot() {
        return this.bipedArmorHead;
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition root = meshdefinition.getRoot();

        PartDefinition bipedArmorHead = root.addOrReplaceChild("bipedArmorHead", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition armorHead = bipedArmorHead.addOrReplaceChild("armorHead", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition mask = armorHead.addOrReplaceChild("mask", CubeListBuilder.create()
                .texOffs(5, 5).addBox(-4.5F, -3.5F, -4.5F, 9.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.ZERO);
        mask.addOrReplaceChild("mask_r1", CubeListBuilder.create()
                .texOffs(44, 25).addBox(-5.0F, -1.2F, -4.8F, 10.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3927F, 0.0F, 0.0F));
        PartDefinition nose = mask.addOrReplaceChild("nose", CubeListBuilder.create(), PartPose.offset(0.0F, -4.3F, -4.9F));
        nose.addOrReplaceChild("nose_r1", CubeListBuilder.create()
                .texOffs(0, 28).addBox(-1.0F, -1.0F, 0.0F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));
        mask.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(11, 26).addBox(-3.0F, -0.5F, -2.0F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(29, 26).addBox(-3.5F, -3.2F, -1.3F, 7.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, -0.3F, -3.7F));

        addEmptyHumanoidParts(root);
        return LayerDefinition.create(meshdefinition, 64, 32);
    }
}
