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

public class TenguMaskModel<T extends LivingEntity> extends MaskModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
            ResourceLocation.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID, "tengu_mask"), "main");

    public final ModelPart bipedHead;

    public TenguMaskModel(ModelPart root) {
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
        PartDefinition mask = bipedHead.addOrReplaceChild("mask", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 7.0F, 4.0F, new CubeDeformation(0.2F))
                .texOffs(24, 0).addBox(-4.0F, -6.0F, -4.7F, 8.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(24, 4).addBox(-3.0F, -2.5F, -4.6F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.ZERO);
        mask.addOrReplaceChild("nose", CubeListBuilder.create()
                .texOffs(0, 12).addBox(-1.0F, -1.0F, -7.0F, 2.0F, 2.0F, 7.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(0.0F, -3.5F, -4.1F, -0.1745F, 0.0F, 0.0F));

        addEmptyHumanoidParts(root);
        return LayerDefinition.create(meshdefinition, 64, 32);
    }
}
