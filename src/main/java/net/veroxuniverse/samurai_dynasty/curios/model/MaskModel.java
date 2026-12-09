package net.veroxuniverse.samurai_dynasty.curios.model;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;

public abstract class MaskModel extends HumanoidModel<HumanoidRenderState> {

    protected MaskModel(ModelPart root) {
        super(root);
    }

    public abstract ModelPart maskRoot();

    protected static void addEmptyHumanoidParts(PartDefinition root) {
        PartDefinition head = root.addOrReplaceChild("head", new CubeListBuilder(), PartPose.ZERO);
        head.addOrReplaceChild("hat", new CubeListBuilder(), PartPose.ZERO);
        root.addOrReplaceChild("body", new CubeListBuilder(), PartPose.ZERO);
        root.addOrReplaceChild("right_arm", new CubeListBuilder(), PartPose.ZERO);
        root.addOrReplaceChild("left_arm", new CubeListBuilder(), PartPose.ZERO);
        root.addOrReplaceChild("right_leg", new CubeListBuilder(), PartPose.ZERO);
        root.addOrReplaceChild("left_leg", new CubeListBuilder(), PartPose.ZERO);
    }

    @Override
    public void setupAnim(HumanoidRenderState state) {
        super.setupAnim(state);
        this.maskRoot().loadPose(this.head.storePose());
    }
}
