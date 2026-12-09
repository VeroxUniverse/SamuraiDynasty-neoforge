package net.veroxuniverse.samurai_dynasty.client.armors.kimono;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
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

    public static void render(GuiGraphicsExtractor guiGraphics, int leftPos, int topPos, ItemStack kimono) {
        int x = leftPos + CENTER_X - WIDTH / 2;
        int y = topPos + TOP_Y;
        Identifier texture = DyeableClothArmor.texture(kimono, "kimono", KimonoArmorRenderer.TEXTURE);

        guiGraphics.blit(RenderPipelines.GUI_TEXTURED, texture, x, y, BACK_U, BACK_V, WIDTH, HEIGHT, BACK_WIDTH, BACK_HEIGHT, TEXTURE_WIDTH, TEXTURE_HEIGHT);

        BannerPatternLayers patterns = kimono.getOrDefault(DataComponents.BANNER_PATTERNS, BannerPatternLayers.EMPTY);
        List<BannerPatternLayers.Layer> layers = patterns.layers();
        if (!layers.isEmpty()) {
            float scaleX = WIDTH / FLAG_WIDTH;
            float scaleY = HEIGHT / FLAG_HEIGHT;
            int spriteWidth = Math.round(SPRITE_SIZE);
            guiGraphics.enableScissor(x, y, x + WIDTH, y + HEIGHT);
            for (BannerPatternLayers.Layer layer : layers) {
                TextureAtlasSprite sprite = Minecraft.getInstance().getAtlasManager().get(Sheets.getBannerSprite(layer.pattern()));
                int color = ARGB.opaque(layer.color().getTextureDiffuseColor());

                guiGraphics.pose().pushMatrix();
                guiGraphics.pose().translate(x - FLAG_U * scaleX, y - FLAG_V * scaleY);
                guiGraphics.pose().scale(scaleX, scaleY);
                guiGraphics.blitSprite(RenderPipelines.GUI_TEXTURED, sprite, 0, 0, spriteWidth, spriteWidth, color);
                guiGraphics.pose().popMatrix();
            }
            guiGraphics.disableScissor();
        }
    }
}
