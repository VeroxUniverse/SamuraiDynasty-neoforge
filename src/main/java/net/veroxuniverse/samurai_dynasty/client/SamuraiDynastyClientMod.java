package net.veroxuniverse.samurai_dynasty.client;

import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.client.color.BaseColorTint;
import net.veroxuniverse.samurai_dynasty.client.color.ClothColorTint;
import net.veroxuniverse.samurai_dynasty.client.entities.StormCrystalRenderer;
import net.veroxuniverse.samurai_dynasty.client.entities.TwoTailedFoxModel;
import net.veroxuniverse.samurai_dynasty.curios.model.KitsuneMaskModel;
import net.veroxuniverse.samurai_dynasty.curios.model.OniFaceMaskModel;
import net.veroxuniverse.samurai_dynasty.curios.model.OniMaskModel;
import net.veroxuniverse.samurai_dynasty.curios.model.TenguMaskModel;
import net.veroxuniverse.samurai_dynasty.particle.BlueFlame;
import net.veroxuniverse.samurai_dynasty.particle.ModParticles;
import net.veroxuniverse.samurai_dynasty.particle.SpiritBlossomLeaves;
import net.veroxuniverse.samurai_dynasty.particle.SpiritWisp;
import net.veroxuniverse.samurai_dynasty.particle.ThwistthornLeaves;

@EventBusSubscriber(modid = SamuraiDynastyMod.MOD_ID, value = Dist.CLIENT)
public class SamuraiDynastyClientMod {

    @SubscribeEvent
    public static void registerParticleFactories(final RegisterParticleProvidersEvent event)
    {
        event.registerSpriteSet(ModParticles.BLUE_FLAME.get(), BlueFlame.Provider::new);
        event.registerSpriteSet(ModParticles.TWISTTHORN_LEAVES.get(), ThwistthornLeaves.Provider::new);
        event.registerSpriteSet(ModParticles.SPIRIT_BLOSSOM_LEAVES.get(), SpiritBlossomLeaves.Provider::new);
        event.registerSpriteSet(ModParticles.SPIRIT_WISP.get(), SpiritWisp.SpiritProvider::new);
        event.registerSpriteSet(ModParticles.TWISTTHORN_WISP.get(), SpiritWisp.TwistthornProvider::new);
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
    public static void registerItemTintSources(final RegisterColorHandlersEvent.ItemTintSources event) {
        event.register(Identifier.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID, "base_color"), BaseColorTint.MAP_CODEC);
        event.register(Identifier.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID, "cloth_color"), ClothColorTint.MAP_CODEC);
    }

}


