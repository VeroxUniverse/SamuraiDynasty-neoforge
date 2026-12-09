package net.veroxuniverse.samurai_dynasty.client.entities;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;

public class TwoTailedFoxModel extends EntityModel<TwoTailedRenderState> {

    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
            Identifier.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID, "two_tailed_fox"), "main");

    private static final float TAIL_REST_X_ROT = -0.05235988F;
    private static final float LEFT_TAIL_SPREAD = 0.39269908F;
    private static final float RIGHT_TAIL_SPREAD = -0.34906584F;
    private static final float TAIL_OFFSET_X = 2.0F;
    private static final float BABY_Y_HEAD_OFFSET = 8.0F;
    private static final float BABY_Z_HEAD_OFFSET = 3.35F;
    private static final float BABY_HEAD_SCALE = 0.75F;
    private static final float BABY_BODY_SCALE = 0.5F;
    private static final float BABY_BODY_Y_OFFSET = 24.0F;

    public final ModelPart head;
    private final ModelPart body;
    private final ModelPart rightHindLeg;
    private final ModelPart leftHindLeg;
    private final ModelPart rightFrontLeg;
    private final ModelPart leftFrontLeg;
    private final ModelPart leftTail;
    private final ModelPart rightTail;
    private float legMotionPos;
    public float headX;
    public float headY;
    public float headZ;

    public TwoTailedFoxModel(ModelPart root) {
        super(root);
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.rightHindLeg = root.getChild("right_hind_leg");
        this.leftHindLeg = root.getChild("left_hind_leg");
        this.rightFrontLeg = root.getChild("right_front_leg");
        this.leftFrontLeg = root.getChild("left_front_leg");
        this.leftTail = this.body.getChild("left_tail");
        this.rightTail = this.body.getChild("right_tail");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition head = root.addOrReplaceChild("head",
                CubeListBuilder.create().texOffs(1, 5).addBox(-3.0F, -2.0F, -5.0F, 8.0F, 6.0F, 6.0F),
                PartPose.offset(-1.0F, 16.5F, -3.0F));
        head.addOrReplaceChild("right_ear",
                CubeListBuilder.create().texOffs(8, 1).addBox(-3.0F, -4.0F, -4.0F, 2.0F, 2.0F, 1.0F),
                PartPose.ZERO);
        head.addOrReplaceChild("left_ear",
                CubeListBuilder.create().texOffs(15, 1).addBox(3.0F, -4.0F, -4.0F, 2.0F, 2.0F, 1.0F),
                PartPose.ZERO);
        head.addOrReplaceChild("nose",
                CubeListBuilder.create().texOffs(6, 18).addBox(-1.0F, 2.01F, -8.0F, 4.0F, 2.0F, 3.0F),
                PartPose.ZERO);

        PartDefinition body = root.addOrReplaceChild("body",
                CubeListBuilder.create().texOffs(24, 15).addBox(-3.0F, 3.999F, -3.5F, 6.0F, 11.0F, 6.0F),
                PartPose.offsetAndRotation(0.0F, 16.0F, -6.0F, (float) (Math.PI / 2), 0.0F, 0.0F));

        CubeDeformation legDeformation = new CubeDeformation(0.001F);
        CubeListBuilder leftLeg = CubeListBuilder.create().texOffs(4, 24).addBox(2.0F, 0.5F, -1.0F, 2.0F, 6.0F, 2.0F, legDeformation);
        CubeListBuilder rightLeg = CubeListBuilder.create().texOffs(13, 24).addBox(2.0F, 0.5F, -1.0F, 2.0F, 6.0F, 2.0F, legDeformation);
        root.addOrReplaceChild("right_hind_leg", rightLeg, PartPose.offset(-5.0F, 17.5F, 7.0F));
        root.addOrReplaceChild("left_hind_leg", leftLeg, PartPose.offset(-1.0F, 17.5F, 7.0F));
        root.addOrReplaceChild("right_front_leg", rightLeg, PartPose.offset(-5.0F, 17.5F, 0.0F));
        root.addOrReplaceChild("left_front_leg", leftLeg, PartPose.offset(-1.0F, 17.5F, 0.0F));

        CubeListBuilder tail = CubeListBuilder.create().texOffs(30, 0).addBox(-2.0F, 0.0F, -1.0F, 4.0F, 9.0F, 5.0F);
        body.addOrReplaceChild("left_tail", tail,
                PartPose.offsetAndRotation(-TAIL_OFFSET_X, 15.0F, -1.0F, TAIL_REST_X_ROT, 0.0F, LEFT_TAIL_SPREAD));
        body.addOrReplaceChild("right_tail", tail,
                PartPose.offsetAndRotation(TAIL_OFFSET_X, 15.0F, -1.0F, TAIL_REST_X_ROT, 0.0F, RIGHT_TAIL_SPREAD));

        return LayerDefinition.create(mesh, 48, 32);
    }

    private void setTails(float xRot, float y, float z) {
        this.leftTail.xRot = xRot;
        this.rightTail.xRot = xRot;
        this.leftTail.zRot = LEFT_TAIL_SPREAD;
        this.rightTail.zRot = RIGHT_TAIL_SPREAD;
        this.leftTail.setPos(-TAIL_OFFSET_X, y, z);
        this.rightTail.setPos(TAIL_OFFSET_X, y, z);
    }

    @Override
    public void setupAnim(TwoTailedRenderState state) {
        super.setupAnim(state);
        float limbSwing = state.walkAnimationPos;
        float limbSwingAmount = state.walkAnimationSpeed;
        float ageInTicks = state.ageInTicks;
        float netHeadYaw = state.yRot;
        float headPitch = state.xRot;
        this.body.xRot = (float) (Math.PI / 2);
        setTails(TAIL_REST_X_ROT, 15.0F, -1.0F);
        this.rightHindLeg.xRot = Mth.cos(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;
        this.leftHindLeg.xRot = Mth.cos(limbSwing * 0.6662F + (float) Math.PI) * 1.4F * limbSwingAmount;
        this.rightFrontLeg.xRot = Mth.cos(limbSwing * 0.6662F + (float) Math.PI) * 1.4F * limbSwingAmount;
        this.leftFrontLeg.xRot = Mth.cos(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;
        this.head.setPos(-1.0F, 16.5F, -3.0F);
        this.head.yRot = 0.0F;
        this.head.zRot = state.headRollAngle;
        this.rightHindLeg.visible = true;
        this.leftHindLeg.visible = true;
        this.rightFrontLeg.visible = true;
        this.leftFrontLeg.visible = true;
        this.body.setPos(0.0F, 16.0F, -6.0F);
        this.body.zRot = 0.0F;
        this.rightHindLeg.setPos(-5.0F, 17.5F, 7.0F);
        this.leftHindLeg.setPos(-1.0F, 17.5F, 7.0F);

        if (state.isCrouching) {
            this.body.xRot = 1.6755161F;
            float crouch = state.crouchAmount;
            this.body.setPos(0.0F, 16.0F + crouch, -6.0F);
            this.head.setPos(-1.0F, 16.5F + crouch, -3.0F);
            this.head.yRot = 0.0F;
        } else if (state.isSleeping) {
            this.body.zRot = (float) (-Math.PI / 2);
            this.body.setPos(0.0F, 21.0F, -6.0F);
            setTails((float) (-Math.PI * 5.0 / 6.0), 15.0F, -1.0F);
            if (state.isBaby) {
                setTails(-2.1816616F, 15.0F, -1.0F);
                this.body.setPos(0.0F, 21.0F, -2.0F);
            }
            this.head.setPos(1.0F, 19.49F, -3.0F);
            this.head.xRot = 0.0F;
            this.head.yRot = (float) (-Math.PI * 2.0 / 3.0);
            this.head.zRot = 0.0F;
            this.rightHindLeg.visible = false;
            this.leftHindLeg.visible = false;
            this.rightFrontLeg.visible = false;
            this.leftFrontLeg.visible = false;
        } else if (state.isSitting) {
            this.body.xRot = (float) (Math.PI / 6);
            this.body.setPos(0.0F, 9.0F, -3.0F);
            setTails((float) (Math.PI / 4), 15.0F, -2.0F);
            this.head.setPos(-1.0F, 10.0F, -0.25F);
            this.head.xRot = 0.0F;
            this.head.yRot = 0.0F;
            if (state.isBaby) {
                this.head.setPos(-1.0F, 13.0F, -3.75F);
            }
            this.rightHindLeg.xRot = (float) (-Math.PI * 5.0 / 12.0);
            this.rightHindLeg.setPos(-5.0F, 21.5F, 6.75F);
            this.leftHindLeg.xRot = (float) (-Math.PI * 5.0 / 12.0);
            this.leftHindLeg.setPos(-1.0F, 21.5F, 6.75F);
            this.rightFrontLeg.xRot = (float) (-Math.PI / 12);
            this.leftFrontLeg.xRot = (float) (-Math.PI / 12);
        }

        if (!state.isSleeping && !state.isFaceplanted && !state.isCrouching) {
            this.head.xRot = headPitch * (float) (Math.PI / 180.0);
            this.head.yRot = netHeadYaw * (float) (Math.PI / 180.0);
        }

        if (state.isSleeping) {
            this.head.xRot = 0.0F;
            this.head.yRot = (float) (-Math.PI * 2.0 / 3.0);
            this.head.zRot = Mth.cos(ageInTicks * 0.027F) / 22.0F;
        }

        if (state.isCrouching) {
            float wiggle = Mth.cos(ageInTicks) * 0.01F;
            this.body.yRot = wiggle;
            this.rightHindLeg.zRot = wiggle;
            this.leftHindLeg.zRot = wiggle;
            this.rightFrontLeg.zRot = wiggle / 2.0F;
            this.leftFrontLeg.zRot = wiggle / 2.0F;
        }

        if (state.isFaceplanted) {
            this.legMotionPos += 0.67F;
            this.rightHindLeg.xRot = Mth.cos(this.legMotionPos * 0.4662F) * 0.1F;
            this.leftHindLeg.xRot = Mth.cos(this.legMotionPos * 0.4662F + (float) Math.PI) * 0.1F;
            this.rightFrontLeg.xRot = Mth.cos(this.legMotionPos * 0.4662F + (float) Math.PI) * 0.1F;
            this.leftFrontLeg.xRot = Mth.cos(this.legMotionPos * 0.4662F) * 0.1F;
        }

        this.headX = this.head.x;
        this.headY = this.head.y;
        this.headZ = this.head.z;

        if (state.isBaby) {
            applyBabyTransform(this.head, BABY_Y_HEAD_OFFSET, BABY_Z_HEAD_OFFSET, BABY_HEAD_SCALE);
            applyBabyTransform(this.body, BABY_BODY_Y_OFFSET, 0.0F, BABY_BODY_SCALE);
            applyBabyTransform(this.rightHindLeg, BABY_BODY_Y_OFFSET, 0.0F, BABY_BODY_SCALE);
            applyBabyTransform(this.leftHindLeg, BABY_BODY_Y_OFFSET, 0.0F, BABY_BODY_SCALE);
            applyBabyTransform(this.rightFrontLeg, BABY_BODY_Y_OFFSET, 0.0F, BABY_BODY_SCALE);
            applyBabyTransform(this.leftFrontLeg, BABY_BODY_Y_OFFSET, 0.0F, BABY_BODY_SCALE);
        }
    }

    private static void applyBabyTransform(ModelPart part, float yOffset, float zOffset, float scale) {
        part.x = part.x * scale;
        part.y = (part.y + yOffset) * scale;
        part.z = (part.z + zOffset) * scale;
        part.xScale = scale;
        part.yScale = scale;
        part.zScale = scale;
    }
}
