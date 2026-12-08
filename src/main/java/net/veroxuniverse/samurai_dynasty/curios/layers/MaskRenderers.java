package net.veroxuniverse.samurai_dynasty.curios.layers;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.curios.model.KitsuneMaskModel;
import net.veroxuniverse.samurai_dynasty.curios.model.MaskModel;
import net.veroxuniverse.samurai_dynasty.curios.model.OniFaceMaskModel;
import net.veroxuniverse.samurai_dynasty.curios.model.OniMaskModel;
import net.veroxuniverse.samurai_dynasty.curios.model.TenguMaskModel;
import net.veroxuniverse.samurai_dynasty.registry.ItemsRegistry;
import top.theillusivec4.curios.api.client.CuriosRendererRegistry;

import java.util.List;
import java.util.function.Function;

public final class MaskRenderers {

    private MaskRenderers() {
    }

    public static void register() {
        for (DeferredItem<Item> item : List.of(ItemsRegistry.ONI_MASK, ItemsRegistry.ONI_MASK_RED, ItemsRegistry.ONI_MASK_WHITE, ItemsRegistry.ONI_MASK_BLUE)) {
            register(item, OniMaskModel::new, OniMaskModel.LAYER_LOCATION, 0.05F);
        }
        for (DeferredItem<Item> item : List.of(ItemsRegistry.ONI_FACE_MASK, ItemsRegistry.ONI_FACE_MASK_BLACK, ItemsRegistry.ONI_FACE_MASK_WHITE, ItemsRegistry.ONI_FACE_MASK_BLUE)) {
            register(item, OniFaceMaskModel::new, OniFaceMaskModel.LAYER_LOCATION, 0.0F);
        }
        for (DeferredItem<Item> item : List.of(ItemsRegistry.KITSUNE_MASK, ItemsRegistry.KITSUNE_MASK_RED, ItemsRegistry.KITSUNE_MASK_BLACK, ItemsRegistry.KITSUNE_MASK_BLUE)) {
            register(item, KitsuneMaskModel::new, KitsuneMaskModel.LAYER_LOCATION, 0.0F);
        }
        for (DeferredItem<Item> item : List.of(ItemsRegistry.TENGU_MASK, ItemsRegistry.TENGU_MASK_BLACK, ItemsRegistry.TENGU_MASK_WHITE, ItemsRegistry.TENGU_MASK_BLUE)) {
            register(item, TenguMaskModel::new, TenguMaskModel.LAYER_LOCATION, 0.0F);
        }
    }

    private static void register(DeferredItem<Item> item, Function<ModelPart, MaskModel<LivingEntity>> factory,
                                 ModelLayerLocation layer, float yOffset) {
        ResourceLocation texture = ResourceLocation.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID,
                "textures/models/armor/" + item.getId().getPath() + ".png");
        CuriosRendererRegistry.register(item.get(), () -> new MaskCurioRenderer(factory, layer, texture, yOffset));
    }
}
