package net.veroxuniverse.samurai_dynasty.client;

import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.client.entities.StormCrystalRenderer;
import net.veroxuniverse.samurai_dynasty.client.entities.TwoTailedFoxModel;
import net.veroxuniverse.samurai_dynasty.curios.model.KitsuneMaskModel;
import net.veroxuniverse.samurai_dynasty.curios.model.OniFaceMaskModel;
import net.veroxuniverse.samurai_dynasty.curios.model.OniMaskModel;
import net.veroxuniverse.samurai_dynasty.curios.model.TenguMaskModel;
import net.veroxuniverse.samurai_dynasty.item.armor.NetheriteSamuraiArmorItem;
import net.veroxuniverse.samurai_dynasty.item.armor.SteelSamuraiArmorItem;
import net.veroxuniverse.samurai_dynasty.item.armor.lib.DyeableClothArmor;
import net.veroxuniverse.samurai_dynasty.particle.BlueFlame;
import net.veroxuniverse.samurai_dynasty.particle.ModParticles;
import net.veroxuniverse.samurai_dynasty.particle.SpiritBlossomLeaves;
import net.veroxuniverse.samurai_dynasty.particle.SpiritWisp;
import net.veroxuniverse.samurai_dynasty.particle.ThwistthornLeaves;
import net.veroxuniverse.samurai_dynasty.registry.ItemsRegistry;

@EventBusSubscriber(modid = SamuraiDynastyMod.MOD_ID, value = Dist.CLIENT)
public class SamuraiDynastyClientMod {

    private static final float KIMONO_ITEM_BRIGHTNESS = 1.41F;

    @SubscribeEvent
    public static void registerParticleFactories(final RegisterParticleProvidersEvent event)
    {
        Minecraft.getInstance().particleEngine.register(ModParticles.BLUE_FLAME.get(), BlueFlame.Provider::new);
        Minecraft.getInstance().particleEngine.register(ModParticles.TWISTTHORN_LEAVES.get(), ThwistthornLeaves.Provider::new);
        Minecraft.getInstance().particleEngine.register(ModParticles.SPIRIT_BLOSSOM_LEAVES.get(), SpiritBlossomLeaves.Provider::new);
        Minecraft.getInstance().particleEngine.register(ModParticles.SPIRIT_WISP.get(), SpiritWisp.SpiritProvider::new);
        Minecraft.getInstance().particleEngine.register(ModParticles.TWISTTHORN_WISP.get(), SpiritWisp.TwistthornProvider::new);
    }

    @SubscribeEvent
    public static void registerLayerRenderers(final EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(OniMaskModel.LAYER_LOCATION, OniMaskModel::createBodyLayer);
        event.registerLayerDefinition(KitsuneMaskModel.LAYER_LOCATION, KitsuneMaskModel::createBodyLayer);
        event.registerLayerDefinition(OniFaceMaskModel.LAYER_LOCATION, OniFaceMaskModel::createBodyLayer);
        event.registerLayerDefinition(TenguMaskModel.LAYER_LOCATION, TenguMaskModel::createBodyLayer);
        event.registerLayerDefinition(TwoTailedFoxModel.LAYER_LOCATION, TwoTailedFoxModel::createBodyLayer);
        event.registerLayerDefinition(StormCrystalRenderer.LAYER_LOCATION, StormCrystalRenderer::createBodyLayer);
    }

    @SubscribeEvent
    public static void itemColors(final RegisterColorHandlersEvent.Item event)
    {
        event.register(
                (stack, color) -> color > 0 ? -1 : SteelSamuraiArmorItem.getColor(stack),
                ItemsRegistry.STEEL_SAMURAI_HELMET.get(),
                ItemsRegistry.STEEL_SAMURAI_CHESTPLATE.get(),
                ItemsRegistry.STEEL_SAMURAI_LEGGINGS.get(),
                ItemsRegistry.STEEL_SAMURAI_BOOTS.get());

        event.register(
                (stack, color) -> color > 0 ? -1 : NetheriteSamuraiArmorItem.getColor(stack),
                ItemsRegistry.NETHERITE_SAMURAI_HELMET.get(),
                ItemsRegistry.NETHERITE_SAMURAI_CHESTPLATE.get(),
                ItemsRegistry.NETHERITE_SAMURAI_LEGGINGS.get(),
                ItemsRegistry.NETHERITE_SAMURAI_BOOTS.get());

        event.register(
                (stack, layer) -> layer == 1 ? DyeableClothArmor.getClothColor(stack, KIMONO_ITEM_BRIGHTNESS) : -1,
                ItemsRegistry.KIMONO.get());

        event.register(
                (stack, layer) -> layer == 1 ? DyeableClothArmor.getClothColor(stack) : -1,
                ItemsRegistry.STEEL_NINJA_HELMET.get(),
                ItemsRegistry.STEEL_NINJA_CHESTPLATE.get(),
                ItemsRegistry.NINJA_LEGGINGS.get(),
                ItemsRegistry.STEEL_NINJA_BOOTS.get(),
                ItemsRegistry.NETHERITE_NINJA_HELMET.get(),
                ItemsRegistry.NETHERITE_NINJA_CHESTPLATE.get(),
                ItemsRegistry.NETHERITE_NINJA_BOOTS.get());
    }

}


