package net.veroxuniverse.samurai_dynasty.client.weapons.nagamaki;

import mod.azure.azurelib.render.item.AzItemRenderer;
import mod.azure.azurelib.render.item.AzItemRendererConfig;
import net.minecraft.resources.Identifier;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;

public class NagamakiItemNetheriteRenderer extends AzItemRenderer {
    private static final Identifier GEO = Identifier.fromNamespaceAndPath(
            SamuraiDynastyMod.MOD_ID,
            "geo/nagamaki.geo.json"
    );

    private static final Identifier TEX = Identifier.fromNamespaceAndPath(
            SamuraiDynastyMod.MOD_ID,
            "textures/weapon/nagamaki_netherite.png"
    );

    public NagamakiItemNetheriteRenderer() {
        super(
                AzItemRendererConfig.builder(GEO, TEX).build()
        );
    }
}