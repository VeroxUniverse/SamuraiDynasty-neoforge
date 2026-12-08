package net.veroxuniverse.samurai_dynasty.client.armors.ninja_armor.netherite;

import mod.azure.azurelib.render.armor.AzArmorRenderer;
import mod.azure.azurelib.render.armor.AzArmorRendererConfig;
import net.minecraft.resources.Identifier;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.client.ArmorAnimator;
import net.veroxuniverse.samurai_dynasty.item.armor.lib.DyeableClothArmor;

public class NetheriteNinjaArmorRenderer extends AzArmorRenderer {
    private static final Identifier MODEL = Identifier.fromNamespaceAndPath(
            SamuraiDynastyMod.MOD_ID,
            "geo/ninja_armor.geo.json"
    );

    public static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(
            SamuraiDynastyMod.MOD_ID,
            "textures/models/armor/ninja_netherite.png"
    );

    public NetheriteNinjaArmorRenderer() {
        super(
                AzArmorRendererConfig.builder(
                                (entity, stack) -> MODEL,
                                (entity, stack) -> DyeableClothArmor.texture(stack, "ninja_netherite", TEXTURE)
                        )
                        .setAnimatorProvider(ArmorAnimator::new)
                        .build()
        );
    }
}
