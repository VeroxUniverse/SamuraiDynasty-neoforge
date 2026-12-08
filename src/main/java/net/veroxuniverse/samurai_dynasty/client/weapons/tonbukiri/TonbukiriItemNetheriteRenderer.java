package net.veroxuniverse.samurai_dynasty.client.weapons.tonbukiri;

import mod.azure.azurelib.render.item.AzItemRenderer;
import mod.azure.azurelib.render.item.AzItemRendererConfig;
import net.minecraft.resources.Identifier;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;

public class TonbukiriItemNetheriteRenderer extends AzItemRenderer {
    private static final Identifier GEO = Identifier.fromNamespaceAndPath(
            SamuraiDynastyMod.MOD_ID,
            "geo/tonbukiri.geo.json"
    );

    private static final Identifier TEX = Identifier.fromNamespaceAndPath(
            SamuraiDynastyMod.MOD_ID,
            "textures/weapon/tonbukiri_netherite.png"
    );

    public TonbukiriItemNetheriteRenderer() {
        super(
                AzItemRendererConfig.builder(GEO, TEX).build()
        );
    }
}