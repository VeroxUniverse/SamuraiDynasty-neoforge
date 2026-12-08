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

public class KitsuneMaskModel<T extends LivingEntity> extends MaskModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
            ResourceLocation.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID, "kitsune_mask"), "main");

    public final ModelPart bipedHead;

    public KitsuneMaskModel(ModelPart root) {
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

        PartDefinition bipedHead = root.addOrReplaceChild("bipedHead", CubeListBuilder.create(), PartPose.offset(0.0F, -0.5F, -3.7F));
        PartDefinition armorHead = bipedHead.addOrReplaceChild("armorHead", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition mask = armorHead.addOrReplaceChild("mask", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 7.0F, 4.0F, new CubeDeformation(0.2F))
                .texOffs(0, 17).addBox(-2.0F, -3.9F, -6.3F, 4.0F, 3.0F, 2.0F, new CubeDeformation(0.1F)), PartPose.ZERO);
        PartDefinition ears = mask.addOrReplaceChild("ears", CubeListBuilder.create(), PartPose.ZERO);
        ears.addOrReplaceChild("mask_r1", CubeListBuilder.create().texOffs(10, 11).mirror()
                .addBox(0.0F, -9.0F, -5.0F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.2849F, -0.274F, -0.7459F));
        ears.addOrReplaceChild("mask_r2", CubeListBuilder.create().texOffs(10, 11)
                .addBox(-3.0F, -9.0F, -5.0F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.2849F, 0.274F, 0.7459F));

        addEmptyHumanoidParts(root);
        return LayerDefinition.create(meshdefinition, 64, 32);
    }
}
