package net.veroxuniverse.samurai_dynasty.item.armor.lib;

import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import org.jetbrains.annotations.Nullable;

public interface DyeableClothArmor {

    int DEFAULT_CLOTH_COLOR = 0x3D3044;

    static boolean isDyeable(ItemStack stack) {
        return stack.getItem() instanceof DyeableClothArmor;
    }

    @Nullable
    static DyeColor getDye(ItemStack stack) {
        return stack.get(DataComponents.BASE_COLOR);
    }

    static int getClothColor(ItemStack stack) {
        DyeColor dye = getDye(stack);
        return 0xFF000000 | (dye == null ? DEFAULT_CLOTH_COLOR : clothColor(dye));
    }

    static int getClothColor(ItemStack stack, float brightness) {
        int color = getClothColor(stack);
        int r = Math.min(255, Math.round(((color >> 16) & 0xFF) * brightness));
        int g = Math.min(255, Math.round(((color >> 8) & 0xFF) * brightness));
        int b = Math.min(255, Math.round((color & 0xFF) * brightness));
        return 0xFF000000 | (r << 16) | (g << 8) | b;
    }

    static ResourceLocation texture(ItemStack stack, String folder, ResourceLocation defaultTexture) {
        DyeColor dye = getDye(stack);
        if (dye == null) {
            return defaultTexture;
        }
        return ResourceLocation.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID,
                "textures/models/armor/" + folder + "/" + dye.getName() + "_" + folder + ".png");
    }

    static int clothColor(DyeColor dye) {
        return switch (dye) {
            case WHITE -> 0xDBE0DF;
            case ORANGE -> 0xDB7019;
            case MAGENTA -> 0xAF44A6;
            case LIGHT_BLUE -> 0x339DBF;
            case YELLOW -> 0xDFBE35;
            case LIME -> 0x70AF1B;
            case PINK -> 0xD57A95;
            case GRAY -> 0x3E4548;
            case LIGHT_GRAY -> 0x8A8A84;
            case CYAN -> 0x138989;
            case PURPLE -> 0x782CA1;
            case BLUE -> 0x343B95;
            case BROWN -> 0x73492C;
            case GREEN -> 0x526D13;
            case RED -> 0x9A2821;
            case BLACK -> 0x2E2E33;
        };
    }
}
