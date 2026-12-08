package net.veroxuniverse.samurai_dynasty.client.entities;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.entity.custom.TwoTailedFox;
import net.veroxuniverse.samurai_dynasty.entity.variant.TwoTailedVariant;

public class TwoTailedRenderer extends MobRenderer<TwoTailedFox, TwoTailedFoxModel<TwoTailedFox>> {

    private static final ResourceLocation DEFAULT_TEXTURE = texture("kitsune_small");
    private static final ResourceLocation DEFAULT_SLEEP_TEXTURE = texture("kitsune_small_sleep");
    private static final ResourceLocation BLUE_TEXTURE = texture("kitsune_small_blue");
    private static final ResourceLocation BLUE_SLEEP_TEXTURE = texture("kitsune_small_blue_sleep");

    public TwoTailedRenderer(EntityRendererProvider.Context context) {
        super(context, new TwoTailedFoxModel<>(context.bakeLayer(TwoTailedFoxModel.LAYER_LOCATION)), 0.4F);
        this.addLayer(new TwoTailedHeldItemLayer(this, context.getItemInHandRenderer()));
    }

    private static ResourceLocation texture(String name) {
        return ResourceLocation.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID, "textures/entity/" + name + ".png");
    }

    @Override
    protected void setupRotations(TwoTailedFox entity, PoseStack poseStack, float bob, float yBodyRot, float partialTick, float scale) {
        super.setupRotations(entity, poseStack, bob, yBodyRot, partialTick, scale);
        if (entity.isPouncing() || entity.isFaceplanted()) {
            float pitch = -Mth.lerp(partialTick, entity.xRotO, entity.getXRot());
            poseStack.mulPose(Axis.XP.rotationDegrees(pitch));
        }
    }

    @Override
    public ResourceLocation getTextureLocation(TwoTailedFox entity) {
        boolean sleeping = entity.isSleeping();
        if (entity.getTwoTailedVariant() == TwoTailedVariant.BLUE) {
            return sleeping ? BLUE_SLEEP_TEXTURE : BLUE_TEXTURE;
        }
        return sleeping ? DEFAULT_SLEEP_TEXTURE : DEFAULT_TEXTURE;
    }
}
