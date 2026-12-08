package net.veroxuniverse.samurai_dynasty.client.raijincloud;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public final class RaijinCloudModel {

    private static ModelPart root;

    private RaijinCloudModel() {
    }

    public static ModelPart root() {
        if (root == null) {
            root = createLayer().bakeRoot();
        }
        return root;
    }

    private static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition parts = mesh.getRoot();
        parts.addOrReplaceChild("cloud", CubeListBuilder.create().mirror()
                .texOffs(76, 110).addBox(8.0F, -6.0F, 2.0F, 16.0F, 8.0F, 10.0F)
                .texOffs(0, 89).addBox(-3.0F, -10.0F, 2.0F, 11.0F, 12.0F, 10.0F)
                .texOffs(74, 71).addBox(-7.0F, -5.0F, -7.0F, 15.0F, 6.0F, 12.0F)
                .texOffs(44, 87).addBox(-16.0F, -10.0F, -7.0F, 9.0F, 11.0F, 12.0F)
                .texOffs(0, 111).addBox(-1.0F, 0.0F, -9.0F, 19.0F, 6.0F, 11.0F)
                .texOffs(88, 89).addBox(-10.0F, -4.0F, -9.0F, 9.0F, 10.0F, 11.0F),
                PartPose.ZERO);
        return LayerDefinition.create(mesh, 256, 128);
    }
}
