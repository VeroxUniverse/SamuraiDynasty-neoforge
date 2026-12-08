package net.veroxuniverse.samurai_dynasty.client.entities;

import com.google.common.collect.Maps;
import mod.azure.azurelib.render.entity.AzEntityRenderer;
import mod.azure.azurelib.render.entity.AzEntityRendererConfig;
import net.minecraft.util.Util;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.entity.custom.TamedKitsuneEntity;
import net.veroxuniverse.samurai_dynasty.entity.variant.KitsuneVariant;

import java.util.Map;

public class TamedKitsuneRenderer extends AzEntityRenderer<TamedKitsuneEntity> {
    private static final Identifier GEO = Identifier.fromNamespaceAndPath(
            SamuraiDynastyMod.MOD_ID,
            "geo/kitsune.geo.json"
    );

    private static final Map<KitsuneVariant, Identifier> LOCATION_BY_VARIANT =
            Util.make(Maps.newEnumMap(KitsuneVariant.class), map -> {
                map.put(KitsuneVariant.DEFAULT,
                        Identifier.fromNamespaceAndPath(
                                SamuraiDynastyMod.MOD_ID,
                                "textures/entity/kitsune.png"
                        ));
                map.put(KitsuneVariant.BLUE,
                        Identifier.fromNamespaceAndPath(
                                SamuraiDynastyMod.MOD_ID,
                                "textures/entity/kitsune_blue.png"
                        ));
            });

    public TamedKitsuneRenderer(EntityRendererProvider.Context context) {
        super(
                AzEntityRendererConfig.<TamedKitsuneEntity>builder(
                                entity -> GEO,
                                entity -> LOCATION_BY_VARIANT.getOrDefault(
                                        entity.getVariant(),
                                        LOCATION_BY_VARIANT.get(KitsuneVariant.DEFAULT)
                                )
                        )
                        .setAnimatorProvider(TamedKitsuneAnimator::new)
                        .setShadowRadius(0.4f)
                        .build(),
                context
        );
    }
}