package net.veroxuniverse.samurai_dynasty.network;

import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.client.raijincloud.RaijinCloudClient;
import net.veroxuniverse.samurai_dynasty.raijincloud.RaijinCloudManager;

@EventBusSubscriber(modid = SamuraiDynastyMod.MOD_ID)
public class ModNetwork {

    @SubscribeEvent
    public static void register(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar("1");
        registrar.playToServer(RaijinCloudTogglePayload.TYPE, RaijinCloudTogglePayload.STREAM_CODEC,
                (payload, context) -> {
                    if (context.player() instanceof ServerPlayer player) {
                        RaijinCloudManager.toggle(player);
                    }
                });
        registrar.playToClient(RaijinCloudStatePayload.TYPE, RaijinCloudStatePayload.STREAM_CODEC,
                (payload, context) -> RaijinCloudClient.handleState(payload));
    }
}
