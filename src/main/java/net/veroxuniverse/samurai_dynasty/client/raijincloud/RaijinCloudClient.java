package net.veroxuniverse.samurai_dynasty.client.raijincloud;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.veroxuniverse.samurai_dynasty.network.RaijinCloudStatePayload;

import java.util.HashSet;
import java.util.Set;

public final class RaijinCloudClient {

    private static final Set<Integer> ACTIVE_PLAYERS = new HashSet<>();
    private static float energy = 1.0F;
    private static boolean selfActive;

    private RaijinCloudClient() {
    }

    public static void handleState(RaijinCloudStatePayload payload) {
        if (payload.active()) {
            ACTIVE_PLAYERS.add(payload.entityId());
        } else {
            ACTIVE_PLAYERS.remove(payload.entityId());
        }
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null && player.getId() == payload.entityId()) {
            energy = payload.energy();
            selfActive = payload.active();
        }
    }

    public static Set<Integer> activePlayers() {
        return ACTIVE_PLAYERS;
    }

    public static float energy() {
        return energy;
    }

    public static boolean isSelfActive() {
        return selfActive;
    }

    public static void reset() {
        ACTIVE_PLAYERS.clear();
        energy = 1.0F;
        selfActive = false;
    }
}
