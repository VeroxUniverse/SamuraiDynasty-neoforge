package net.veroxuniverse.samurai_dynasty.client.armors.samurai_armor.steel;

import mod.azure.azurelib.render.armor.AzArmorRenderer;
import mod.azure.azurelib.render.armor.AzArmorRendererConfig;
import net.minecraft.resources.Identifier;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.client.ArmorAnimator;
import net.veroxuniverse.samurai_dynasty.item.armor.SteelSamuraiArmorItem;

public class SteelSamuraiArmorRenderer extends AzArmorRenderer {

    private static final Identifier MODEL = Identifier.fromNamespaceAndPath(
            SamuraiDynastyMod.MOD_ID,
            "geo/samurai_armor_new.geo.json"
    );

    private static final Identifier DEFAULT_TEXTURE = Identifier.fromNamespaceAndPath(
            SamuraiDynastyMod.MOD_ID,
            "textures/models/armor/steel_samurai/red_samurai_armor.png"
    );

    public SteelSamuraiArmorRenderer() {
        super(
                AzArmorRendererConfig.builder(
                                (entity, stack) -> MODEL,
                                (entity, stack) -> {

                                    if (!(stack.getItem() instanceof SteelSamuraiArmorItem armor)) {
                                        return DEFAULT_TEXTURE;
                                    }

                                    String colorName = armor.getColorNameFromRGB(SteelSamuraiArmorItem.getColor(stack));

                                    return Identifier.fromNamespaceAndPath(
                                            SamuraiDynastyMod.MOD_ID,
                                            "textures/models/armor/steel_samurai/" + colorName + "_samurai_armor.png"
                                    );
                                }

                        )
                        .setAnimatorProvider(ArmorAnimator::new)
                        .build()
        );
    }
}
