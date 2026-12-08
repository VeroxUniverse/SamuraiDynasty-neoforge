package net.veroxuniverse.samurai_dynasty.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.fog.FogRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.material.FogType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.ViewportEvent;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.particle.ModParticles;
import net.veroxuniverse.samurai_dynasty.worldgen.biomes.ModBiomes;

@EventBusSubscriber(modid = SamuraiDynastyMod.MOD_ID, value = Dist.CLIENT)
public class BiomeAtmosphereEvents {

    private enum Mood {
        NONE,
        SPIRIT_BLOSSOM,
        TWISTTHORN
    }

    private static final int WISP_ATTEMPTS_PER_TICK = 2;
    private static final int WISP_HORIZONTAL_RANGE = 18;
    private static final int WISP_VERTICAL_RANGE = 6;
    private static final long NIGHT_START = 13000L;
    private static final long NIGHT_END = 23000L;

    private static final float FADE_SPEED = 0.02F;
    private static final float SPIRIT_FAR_SCALE = 0.7F;
    private static final float TWISTTHORN_FAR_SCALE = 0.45F;
    private static final float NEAR_SCALE = 0.05F;
    private static final float FOG_TINT_STRENGTH = 0.45F;

    private static final float[] SPIRIT_MIST = {0.93F, 0.86F, 0.92F};
    private static final float[] TWISTTHORN_MIST = {0.36F, 0.32F, 0.44F};

    private static Mood mood = Mood.NONE;
    private static Mood lastMood = Mood.NONE;
    private static float mistFactor = 0.0F;

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft minecraft = Minecraft.getInstance();
        ClientLevel level = minecraft.level;
        LocalPlayer player = minecraft.player;
        if (level == null || player == null || minecraft.isPaused()) {
            return;
        }

        mood = moodAt(level, player.blockPosition());
        if (mood != Mood.NONE) {
            lastMood = mood;
            mistFactor = Math.min(1.0F, mistFactor + FADE_SPEED);
        } else {
            mistFactor = Math.max(0.0F, mistFactor - FADE_SPEED);
        }

        if (mood != Mood.NONE && isNight(level)) {
            spawnWisps(level, player);
        }
    }

    @SubscribeEvent
    public static void onRenderFog(ViewportEvent.RenderFog event) {
        if (mistFactor <= 0.0F || lastMood == Mood.NONE) {
            return;
        }
        if (event.getMode() != FogRenderer.FogMode.FOG_TERRAIN) {
            return;
        }
        if (event.getCamera().getFluidInCamera() != FogType.NONE) {
            return;
        }

        float farScale = lastMood == Mood.TWISTTHORN ? TWISTTHORN_FAR_SCALE : SPIRIT_FAR_SCALE;
        float far = event.getFarPlaneDistance();
        float targetFar = far * farScale;
        float newFar = Mth.lerp(mistFactor, far, targetFar);
        float newNear = Mth.lerp(mistFactor, event.getNearPlaneDistance(), targetFar * NEAR_SCALE);
        event.setFarPlaneDistance(newFar);
        event.setNearPlaneDistance(newNear);
        event.setCanceled(true);
    }

    @SubscribeEvent
    public static void onFogColor(ViewportEvent.ComputeFogColor event) {
        if (mistFactor <= 0.0F || lastMood == Mood.NONE) {
            return;
        }
        if (event.getCamera().getFluidInCamera() != FogType.NONE) {
            return;
        }
        float[] tint = lastMood == Mood.TWISTTHORN ? TWISTTHORN_MIST : SPIRIT_MIST;
        float strength = mistFactor * FOG_TINT_STRENGTH;
        event.setRed(Mth.lerp(strength, event.getRed(), tint[0]));
        event.setGreen(Mth.lerp(strength, event.getGreen(), tint[1]));
        event.setBlue(Mth.lerp(strength, event.getBlue(), tint[2]));
    }

    private static Mood moodAt(ClientLevel level, BlockPos pos) {
        Holder<Biome> biome = level.getBiome(pos);
        if (biome.is(ModBiomes.SPIRIT_BLOSSOM_FOREST)) {
            return Mood.SPIRIT_BLOSSOM;
        }
        if (biome.is(ModBiomes.TWISTTHORN_FOREST)) {
            return Mood.TWISTTHORN;
        }
        return Mood.NONE;
    }

    private static boolean isNight(ClientLevel level) {
        long time = level.getDayTime() % 24000L;
        return time >= NIGHT_START && time <= NIGHT_END;
    }

    private static void spawnWisps(ClientLevel level, LocalPlayer player) {
        RandomSource random = level.random;
        for (int i = 0; i < WISP_ATTEMPTS_PER_TICK; i++) {
            BlockPos pos = player.blockPosition().offset(
                    random.nextInt(WISP_HORIZONTAL_RANGE * 2 + 1) - WISP_HORIZONTAL_RANGE,
                    random.nextInt(WISP_VERTICAL_RANGE * 2 + 1) - WISP_VERTICAL_RANGE / 2,
                    random.nextInt(WISP_HORIZONTAL_RANGE * 2 + 1) - WISP_HORIZONTAL_RANGE);
            if (!level.getBlockState(pos).isAir()) {
                continue;
            }
            Mood wispMood = moodAt(level, pos);
            if (wispMood == Mood.NONE) {
                continue;
            }
            SimpleParticleType type = wispMood == Mood.TWISTTHORN
                    ? ModParticles.TWISTTHORN_WISP.get()
                    : ModParticles.SPIRIT_WISP.get();
            level.addParticle(type,
                    pos.getX() + random.nextDouble(),
                    pos.getY() + random.nextDouble(),
                    pos.getZ() + random.nextDouble(),
                    0.0D, 0.0D, 0.0D);
        }
    }
}
