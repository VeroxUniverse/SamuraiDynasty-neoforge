package net.veroxuniverse.samurai_dynasty.client.raijincloud;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.Mth;
import net.minecraft.util.context.ContextKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.ExtractLevelRenderStateEvent;
import net.neoforged.neoforge.client.event.RenderGuiLayerEvent;
import net.neoforged.neoforge.client.event.SubmitCustomGeometryEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.network.RaijinCloudTogglePayload;
import net.veroxuniverse.samurai_dynasty.raijincloud.RaijinCloudManager;

import java.util.ArrayList;
import java.util.List;

@EventBusSubscriber(modid = SamuraiDynastyMod.MOD_ID, value = Dist.CLIENT)
public class RaijinCloudClientEvents {

    private static final Identifier CLOUD_TEXTURE = Identifier.fromNamespaceAndPath(
            SamuraiDynastyMod.MOD_ID, "textures/entity/raijin.png");
    private static final Identifier BAR_BACKGROUND = Identifier.withDefaultNamespace("hud/jump_bar_background");
    private static final Identifier BAR_PROGRESS = Identifier.withDefaultNamespace("hud/jump_bar_progress");
    private static final ContextKey<List<CloudRenderState>> CLOUDS = new ContextKey<>(
            Identifier.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID, "raijin_clouds"));

    private static final float CLOUD_SCALE = 0.55F;
    private static final float CLOUD_TOP = 10.0F;
    private static final float CLOUD_CENTER_X = -4.0F;
    private static final float CLOUD_CENTER_Z = 1.5F;
    private static final float FEET_SINK = 0.25F;

    private record CloudRenderState(Vec3 pos, float yaw, float bob, int light) {
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        while (RaijinCloudKeys.RAIJIN_CLOUD.consumeClick()) {
            if (player != null && (RaijinCloudClient.isSelfActive() || RaijinCloudManager.isFullSet(player))) {
                ClientPacketDistributor.sendToServer(new RaijinCloudTogglePayload());
            }
        }
        if (minecraft.level == null || minecraft.isPaused()) {
            return;
        }
        for (int id : RaijinCloudClient.activePlayers()) {
            if (minecraft.level.getEntity(id) instanceof Player rider) {
                rider.walkAnimation.update(0.0F, 1.0F, 1.0F);
                rider.walkAnimation.update(0.0F, 1.0F, 1.0F);
            }
        }
    }

    @SubscribeEvent
    public static void onLoggingOut(ClientPlayerNetworkEvent.LoggingOut event) {
        RaijinCloudClient.reset();
    }

    private static boolean showBar(LocalPlayer player) {
        if (player == null || player.isSpectator()) {
            return false;
        }
        return RaijinCloudClient.isSelfActive()
                || (RaijinCloudClient.energy() < 1.0F && RaijinCloudManager.isFullSet(player));
    }

    @SubscribeEvent
    public static void onRenderGuiLayer(RenderGuiLayerEvent.Pre event) {
        boolean bar = event.getName().equals(VanillaGuiLayers.CONTEXTUAL_INFO_BAR_BACKGROUND);
        boolean other = event.getName().equals(VanillaGuiLayers.CONTEXTUAL_INFO_BAR)
                || event.getName().equals(VanillaGuiLayers.EXPERIENCE_LEVEL);
        if (!bar && !other) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (!showBar(minecraft.player)) {
            return;
        }
        event.setCanceled(true);
        if (bar) {
            GuiGraphicsExtractor graphics = event.getGuiGraphics();
            int x = graphics.guiWidth() / 2 - 91;
            int y = graphics.guiHeight() - 29;
            graphics.blitSprite(RenderPipelines.GUI_TEXTURED, BAR_BACKGROUND, x, y, 182, 5);
            int width = (int) (RaijinCloudClient.energy() * 183.0F);
            if (width > 0) {
                graphics.blitSprite(RenderPipelines.GUI_TEXTURED, BAR_PROGRESS, 182, 5, 0, 0, x, y, width, 5);
            }
        }
    }

    @SubscribeEvent
    public static void onExtractLevel(ExtractLevelRenderStateEvent event) {
        if (RaijinCloudClient.activePlayers().isEmpty()) {
            event.getRenderState().setRenderData(CLOUDS, null);
            return;
        }
        ClientLevel level = event.getLevel();
        float partialTick = event.getDeltaTracker().getGameTimeDeltaPartialTick(false);
        List<CloudRenderState> clouds = new ArrayList<>();
        for (int id : RaijinCloudClient.activePlayers()) {
            Entity entity = level.getEntity(id);
            if (!(entity instanceof Player player) || player.isRemoved()) {
                continue;
            }
            Vec3 pos = player.getPosition(partialTick);
            float yaw = Mth.rotLerp(partialTick, player.yBodyRotO, player.yBodyRot);
            float bob = Mth.sin((player.tickCount + partialTick) * 0.12F) * 0.03F;
            int light = LightCoordsUtil.getLightCoords(level, BlockPos.containing(pos));
            clouds.add(new CloudRenderState(pos, yaw, bob, light));
        }
        event.getRenderState().setRenderData(CLOUDS, clouds);
    }

    @SubscribeEvent
    public static void onSubmitGeometry(SubmitCustomGeometryEvent event) {
        List<CloudRenderState> clouds = event.getLevelRenderState().getRenderData(CLOUDS);
        if (clouds == null || clouds.isEmpty()) {
            return;
        }
        Vec3 camera = event.getLevelRenderState().cameraRenderState.pos;
        PoseStack poseStack = event.getPoseStack();
        RenderType renderType = RenderTypes.entityCutout(CLOUD_TEXTURE);
        float unit = CLOUD_SCALE / 16.0F;

        for (CloudRenderState cloud : clouds) {
            Vec3 pos = cloud.pos();
            poseStack.pushPose();
            poseStack.translate(pos.x - camera.x, pos.y - camera.y, pos.z - camera.z);
            poseStack.rotate(Axis.YP.rotationDegrees(180.0F - cloud.yaw()));
            poseStack.translate(-CLOUD_CENTER_X * unit, -CLOUD_TOP * unit + FEET_SINK + cloud.bob(), -CLOUD_CENTER_Z * unit);
            poseStack.scale(-CLOUD_SCALE, -CLOUD_SCALE, CLOUD_SCALE);
            event.getSubmitNodeCollector().submitModelPart(RaijinCloudModel.root(), poseStack, renderType, cloud.light(), OverlayTexture.NO_OVERLAY, null);
            poseStack.popPose();
        }
    }
}
