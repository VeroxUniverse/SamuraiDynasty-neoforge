package net.veroxuniverse.samurai_dynasty.client.armors.kimono;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BannerPatternLayers;
import net.veroxuniverse.samurai_dynasty.item.armor.lib.DyeableClothArmor;

import java.util.List;

public final class KimonoLoomPreview {

    public static final int CENTER_X = 151;
    public static final int TOP_Y = 8;
    public static final int HEIGHT = 40;
    public static final int WIDTH = 18;

    private static final int BACK_U = 56;
    private static final int BACK_V = 5;
    private static final int BACK_WIDTH = 8;
    private static final int BACK_HEIGHT = 19;
    private static final int TEXTURE_WIDTH = 64;
    private static final int TEXTURE_HEIGHT = 32;

    private static final float FLAG_U = 1.0F;
    private static final float FLAG_V = 1.0F;
    private static final float FLAG_WIDTH = 20.0F;
    private static final float FLAG_HEIGHT = 40.0F;
    private static final float SPRITE_SIZE = 64.0F;

    private KimonoLoomPreview() {
    }

    public static void render(GuiGraphics guiGraphics, int leftPos, int topPos, ItemStack kimono) {
        int x = leftPos + CENTER_X - WIDTH / 2;
        int y = topPos + TOP_Y;
        ResourceLocation texture = DyeableClothArmor.texture(kimono, "kimono", KimonoArmorRenderer.TEXTURE);

        guiGraphics.pose().pushPose();
        guiGraphics.pose().translate(0.0F, 0.0F, 100.0F);
        guiGraphics.blit(texture, x, y, WIDTH, HEIGHT, BACK_U, BACK_V, BACK_WIDTH, BACK_HEIGHT, TEXTURE_WIDTH, TEXTURE_HEIGHT);

        BannerPatternLayers patterns = kimono.getOrDefault(DataComponents.BANNER_PATTERNS, BannerPatternLayers.EMPTY);
        List<BannerPatternLayers.Layer> layers = patterns.layers();
        if (!layers.isEmpty()) {
            float scaleX = WIDTH / FLAG_WIDTH;
            float scaleY = HEIGHT / FLAG_HEIGHT;
            int spriteWidth = Math.round(SPRITE_SIZE);
            guiGraphics.enableScissor(x, y, x + WIDTH, y + HEIGHT);
            for (BannerPatternLayers.Layer layer : layers) {
                TextureAtlasSprite sprite = Sheets.getBannerMaterial(layer.pattern()).sprite();
                int color = layer.color().getTextureDiffuseColor();
                float red = ((color >> 16) & 0xFF) / 255.0F;
                float green = ((color >> 8) & 0xFF) / 255.0F;
                float blue = (color & 0xFF) / 255.0F;

                guiGraphics.pose().pushPose();
                guiGraphics.pose().translate(x - FLAG_U * scaleX, y - FLAG_V * scaleY, 1.0F);
                guiGraphics.pose().scale(scaleX, scaleY, 1.0F);
                guiGraphics.blit(0, 0, 0, spriteWidth, spriteWidth, sprite, red, green, blue, 1.0F);
                guiGraphics.pose().popPose();
            }
            guiGraphics.disableScissor();
        }
        guiGraphics.pose().popPose();
    }
}
