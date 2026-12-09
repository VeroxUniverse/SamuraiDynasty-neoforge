package net.veroxuniverse.samurai_dynasty.client.raijincloud;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.settings.KeyConflictContext;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;

@EventBusSubscriber(modid = SamuraiDynastyMod.MOD_ID, value = Dist.CLIENT)
public class RaijinCloudKeys {

    public static final KeyMapping.Category CATEGORY = new KeyMapping.Category(
            Identifier.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID, SamuraiDynastyMod.MOD_ID));

    public static final KeyMapping RAIJIN_CLOUD = new KeyMapping(
            "key.samurai_dynasty.raijin_cloud",
            KeyConflictContext.IN_GAME,
            InputConstants.Type.KEYBOARD,
            InputConstants.KEY_V,
            CATEGORY);

    @SubscribeEvent
    public static void register(RegisterKeyMappingsEvent event) {
        event.registerCategory(CATEGORY);
        event.register(RAIJIN_CLOUD);
    }
}
