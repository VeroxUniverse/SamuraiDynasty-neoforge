package net.veroxuniverse.samurai_dynasty.client.armors.kimono;

import mod.azure.azurelib.render.armor.AzArmorRenderer;
import mod.azure.azurelib.render.armor.AzArmorRendererConfig;
import net.minecraft.resources.Identifier;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.client.ArmorAnimator;
import net.veroxuniverse.samurai_dynasty.item.armor.lib.DyeableClothArmor;

public class KimonoArmorRenderer extends AzArmorRenderer {
    private static final Identifier MODEL = Identifier.fromNamespaceAndPath(
            SamuraiDynastyMod.MOD_ID,
            "geo/kimono.geo.json"
    );

    public static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(
            SamuraiDynastyMod.MOD_ID,
            "textures/models/armor/kimono.png"
    );

    public KimonoArmorRenderer() {
        super(
                AzArmorRendererConfig.builder(
                                (entity, stack) -> MODEL,
                                (entity, stack) -> DyeableClothArmor.texture(stack, "kimono", TEXTURE)
                        )
                        .addRenderLayer(new KimonoBannerLayer())
                        .setAnimatorProvider(ArmorAnimator::new)
                        .build()
        );
    }
}
