package net.veroxuniverse.samurai_dynasty.client.entities;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.HoldingEntityRenderState;
import net.minecraft.resources.Identifier;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.entity.custom.TwoTailedFox;
import net.veroxuniverse.samurai_dynasty.entity.variant.TwoTailedVariant;

public class TwoTailedRenderer extends MobRenderer<TwoTailedFox, TwoTailedRenderState, TwoTailedFoxModel> {

    private static final Identifier DEFAULT_TEXTURE = texture("kitsune_small");
    private static final Identifier DEFAULT_SLEEP_TEXTURE = texture("kitsune_small_sleep");
    private static final Identifier BLUE_TEXTURE = texture("kitsune_small_blue");
    private static final Identifier BLUE_SLEEP_TEXTURE = texture("kitsune_small_blue_sleep");

    public TwoTailedRenderer(EntityRendererProvider.Context context) {
        super(context, new TwoTailedFoxModel(context.bakeLayer(TwoTailedFoxModel.LAYER_LOCATION)), 0.4F);
        this.addLayer(new TwoTailedHeldItemLayer(this));
    }

    private static Identifier texture(String name) {
        return Identifier.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID, "textures/entity/" + name + ".png");
    }

    @Override
    public TwoTailedRenderState createRenderState() {
        return new TwoTailedRenderState();
    }

    @Override
    public void extractRenderState(TwoTailedFox entity, TwoTailedRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        HoldingEntityRenderState.extractHoldingEntityRenderState(entity, state, this.itemModelResolver);
        state.headRollAngle = entity.getHeadRollAngle(partialTicks);
        state.isCrouching = entity.isCrouching();
        state.crouchAmount = entity.getCrouchAmount(partialTicks);
        state.isSleeping = entity.isSleeping();
        state.isSitting = entity.isSitting();
        state.isFaceplanted = entity.isFaceplanted();
        state.isPouncing = entity.isPouncing();
        state.variant = entity.getVariant();
        state.twoTailedVariant = entity.getTwoTailedVariant();
    }

    @Override
    protected void setupRotations(TwoTailedRenderState state, PoseStack poseStack, float bodyRot, float entityScale) {
        super.setupRotations(state, poseStack, bodyRot, entityScale);
        if (state.isPouncing || state.isFaceplanted) {
            poseStack.rotate(Axis.XP.rotationDegrees(-state.xRot));
        }
    }

    @Override
    public Identifier getTextureLocation(TwoTailedRenderState state) {
        boolean sleeping = state.isSleeping;
        if (state.twoTailedVariant == TwoTailedVariant.BLUE) {
            return sleeping ? BLUE_SLEEP_TEXTURE : BLUE_TEXTURE;
        }
        return sleeping ? DEFAULT_SLEEP_TEXTURE : DEFAULT_TEXTURE;
    }
}
