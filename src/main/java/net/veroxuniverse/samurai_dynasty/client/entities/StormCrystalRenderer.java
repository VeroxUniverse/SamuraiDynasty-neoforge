package net.veroxuniverse.samurai_dynasty.client.entities;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.Mth;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.entity.custom.StormCrystalEntity;
import org.joml.Quaternionf;

public class StormCrystalRenderer extends EntityRenderer<StormCrystalEntity, StormCrystalRenderState> {

    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
            Identifier.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID, "storm_crystal"), "main");
    private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(
            SamuraiDynastyMod.MOD_ID, "textures/entity/storm_crystal.png");
    private static final RenderType RENDER_TYPE = RenderTypes.entityCutout(TEXTURE);
    private static final float SIN_45 = (float) Math.sin(Math.PI / 4.0D);

    private final ModelPart cube;
    private final ModelPart glass;
    private final ModelPart base;

    public StormCrystalRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.shadowRadius = 0.5F;
        ModelPart root = context.bakeLayer(LAYER_LOCATION);
        this.glass = root.getChild("glass");
        this.cube = root.getChild("cube");
        this.base = root.getChild("base");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("glass", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F), PartPose.ZERO);
        root.addOrReplaceChild("cube", CubeListBuilder.create().texOffs(32, 0).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F), PartPose.ZERO);
        root.addOrReplaceChild("base", CubeListBuilder.create().texOffs(0, 16).addBox(-6.0F, 0.0F, -6.0F, 12.0F, 4.0F, 12.0F), PartPose.ZERO);
        return LayerDefinition.create(mesh, 64, 32);
    }

    public static float getBob(float time) {
        float bob = Mth.sin(time * 0.2F) / 2.0F + 0.5F;
        bob = (bob * bob + bob) * 0.4F;
        return bob - 1.4F;
    }

    @Override
    public StormCrystalRenderState createRenderState() {
        return new StormCrystalRenderState();
    }

    @Override
    public void extractRenderState(StormCrystalEntity entity, StormCrystalRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.time = entity.time + partialTicks;
    }

    @Override
    public void submit(StormCrystalRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        poseStack.pushPose();
        float bob = getBob(state.time);
        float spin = state.time * 3.0F;
        int light = LightCoordsUtil.FULL_BRIGHT;
        int overlay = OverlayTexture.NO_OVERLAY;
        Quaternionf tilt = new Quaternionf().setAngleAxis((float) Math.PI / 3.0F, SIN_45, 0.0F, SIN_45);

        poseStack.scale(2.0F, 2.0F, 2.0F);
        submitNodeCollector.submitModelPart(this.base, poseStack, RENDER_TYPE, state.lightCoords, overlay, null);
        poseStack.translate(0.0F, 1.5F + bob / 2.0F, 0.0F);
        poseStack.rotate(Axis.YP.rotationDegrees(spin));
        poseStack.rotate(tilt);
        submitNodeCollector.submitModelPart(this.glass, poseStack, RENDER_TYPE, light, overlay, null);
        poseStack.scale(0.875F, 0.875F, 0.875F);
        poseStack.rotate(tilt);
        poseStack.rotate(Axis.YP.rotationDegrees(spin));
        submitNodeCollector.submitModelPart(this.glass, poseStack, RENDER_TYPE, light, overlay, null);
        poseStack.scale(0.875F, 0.875F, 0.875F);
        poseStack.rotate(tilt);
        poseStack.rotate(Axis.YP.rotationDegrees(spin));
        submitNodeCollector.submitModelPart(this.cube, poseStack, RENDER_TYPE, light, overlay, null);
        poseStack.popPose();
        super.submit(state, poseStack, submitNodeCollector, camera);
    }
}
