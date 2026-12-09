package net.veroxuniverse.samurai_dynasty.client.armors.kimono;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import mod.azure.azurelib.model.AzBone;
import mod.azure.azurelib.render.AzBufferSource;
import mod.azure.azurelib.render.AzRendererPipelineContext;
import mod.azure.azurelib.render.armor.AzArmorRendererPipelineContext;
import mod.azure.azurelib.render.layer.AzRenderLayer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BannerPatternLayers;

import java.util.List;
import java.util.UUID;

public class KimonoBannerLayer implements AzRenderLayer<UUID, ItemStack> {

    public static final String BONE_NAME = "chestplate";
    public static final float HALF_WIDTH = 4.4F;
    public static final float BOTTOM = 4.6F;
    public static final float TOP = 24.4F;
    public static final float DEPTH = 2.92F;
    public static final boolean MIRROR = false;

    private static final float U0 = 1.0F / 64.0F;
    private static final float U1 = 21.0F / 64.0F;
    private static final float V0 = 1.0F / 64.0F;
    private static final float V1 = 41.0F / 64.0F;

    @Override
    public void preRender(AzRendererPipelineContext<UUID, ItemStack> context) {
    }

    @Override
    public void render(AzRendererPipelineContext<UUID, ItemStack> context) {
    }

    @Override
    public void renderForBone(AzRendererPipelineContext<UUID, ItemStack> context, AzBone bone) {
        if (!BONE_NAME.equals(bone.getName()) || !(context instanceof AzArmorRendererPipelineContext armorContext)) {
            return;
        }
        ItemStack stack = armorContext.currentStack();
        if (stack == null) {
            return;
        }
        BannerPatternLayers patterns = stack.getOrDefault(DataComponents.BANNER_PATTERNS, BannerPatternLayers.EMPTY);
        List<BannerPatternLayers.Layer> layers = patterns.layers();
        if (layers.isEmpty()) {
            return;
        }

        PoseStack.Pose pose = context.poseStack().last();
        AzBufferSource buffers = context.multiBufferSource();
        int light = context.packedLight();
        int overlay = context.packedOverlay();

        for (BannerPatternLayers.Layer layer : layers) {
            SpriteId spriteId = Sheets.getBannerSprite(layer.pattern());
            TextureAtlasSprite sprite = Minecraft.getInstance().getAtlasManager().get(spriteId);
            drawQuad(pose, sprite.wrap(buffers.getBuffer(spriteId.renderType(RenderTypes::bannerPattern))),
                    layer.color().getTextureDiffuseColor() | 0xFF000000, light, overlay);
        }

        if (context.renderType() != null) {
            context.setVertexConsumer(buffers.getBuffer(context.renderType()));
        }
    }

    private static void drawQuad(PoseStack.Pose pose, VertexConsumer consumer, int color, int light, int overlay) {
        float left = -HALF_WIDTH / 16.0F;
        float right = HALF_WIDTH / 16.0F;
        float bottom = BOTTOM / 16.0F;
        float top = TOP / 16.0F;
        float z = DEPTH / 16.0F;
        float uLeft = MIRROR ? U1 : U0;
        float uRight = MIRROR ? U0 : U1;

        vertex(pose, consumer, left, top, z, uLeft, V0, color, light, overlay, 1.0F);
        vertex(pose, consumer, left, bottom, z, uLeft, V1, color, light, overlay, 1.0F);
        vertex(pose, consumer, right, bottom, z, uRight, V1, color, light, overlay, 1.0F);
        vertex(pose, consumer, right, top, z, uRight, V0, color, light, overlay, 1.0F);

        vertex(pose, consumer, right, top, z, uRight, V0, color, light, overlay, -1.0F);
        vertex(pose, consumer, right, bottom, z, uRight, V1, color, light, overlay, -1.0F);
        vertex(pose, consumer, left, bottom, z, uLeft, V1, color, light, overlay, -1.0F);
        vertex(pose, consumer, left, top, z, uLeft, V0, color, light, overlay, -1.0F);
    }

    private static void vertex(PoseStack.Pose pose, VertexConsumer consumer, float x, float y, float z,
                               float u, float v, int color, int light, int overlay, float normalZ) {
        consumer.addVertex(pose, x, y, z)
                .setColor(color)
                .setUv(u, v)
                .setOverlay(overlay)
                .setLight(light)
                .setNormal(pose, 0.0F, 0.0F, normalZ);
    }
}
