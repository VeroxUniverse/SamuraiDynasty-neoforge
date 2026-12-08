package net.veroxuniverse.samurai_dynasty.client.raijincloud;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.settings.KeyConflictContext;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import org.lwjgl.glfw.GLFW;

@EventBusSubscriber(modid = SamuraiDynastyMod.MOD_ID, value = Dist.CLIENT)
public class RaijinCloudKeys {

    public static final KeyMapping RAIJIN_CLOUD = new KeyMapping(
            "key.samurai_dynasty.raijin_cloud",
            KeyConflictContext.IN_GAME,
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_V,
            "key.categories.samurai_dynasty");

    @SubscribeEvent
    public static void register(RegisterKeyMappingsEvent event) {
        event.register(RAIJIN_CLOUD);
    }
}
