package net.veroxuniverse.samurai_dynasty.client.raijincloud;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RenderGuiLayerEvent;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import net.neoforged.neoforge.network.PacketDistributor;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import net.veroxuniverse.samurai_dynasty.network.RaijinCloudTogglePayload;
import net.veroxuniverse.samurai_dynasty.raijincloud.RaijinCloudManager;

@EventBusSubscriber(modid = SamuraiDynastyMod.MOD_ID, value = Dist.CLIENT)
public class RaijinCloudClientEvents {

    private static final ResourceLocation CLOUD_TEXTURE = ResourceLocation.fromNamespaceAndPath(
            SamuraiDynastyMod.MOD_ID, "textures/entity/raijin.png");
    private static final ResourceLocation BAR_BACKGROUND = ResourceLocation.withDefaultNamespace("hud/jump_bar_background");
    private static final ResourceLocation BAR_PROGRESS = ResourceLocation.withDefaultNamespace("hud/jump_bar_progress");

    private static final float CLOUD_SCALE = 0.55F;
    private static final float CLOUD_TOP = 10.0F;
    private static final float CLOUD_CENTER_X = -4.0F;
    private static final float CLOUD_CENTER_Z = 1.5F;
    private static final float FEET_SINK = 0.25F;

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        while (RaijinCloudKeys.RAIJIN_CLOUD.consumeClick()) {
            if (player != null && (RaijinCloudClient.isSelfActive() || RaijinCloudManager.isFullSet(player))) {
                PacketDistributor.sendToServer(new RaijinCloudTogglePayload());
            }
        }
        if (minecraft.level == null || minecraft.isPaused()) {
            return;
        }
        for (int id : RaijinCloudClient.activePlayers()) {
            if (minecraft.level.getEntity(id) instanceof Player rider) {
                rider.walkAnimation.update(0.0F, 1.0F);
                rider.walkAnimation.update(0.0F, 1.0F);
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
        boolean bar = event.getName().equals(VanillaGuiLayers.EXPERIENCE_BAR);
        boolean level = event.getName().equals(VanillaGuiLayers.EXPERIENCE_LEVEL);
        if (!bar && !level) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (!showBar(minecraft.player)) {
            return;
        }
        event.setCanceled(true);
        if (bar) {
            GuiGraphics graphics = event.getGuiGraphics();
            int x = graphics.guiWidth() / 2 - 91;
            int y = graphics.guiHeight() - 29;
            graphics.blitSprite(BAR_BACKGROUND, x, y, 182, 5);
            int width = (int) (RaijinCloudClient.energy() * 183.0F);
            if (width > 0) {
                graphics.blitSprite(BAR_PROGRESS, 182, 5, 0, 0, x, y, width, 5);
            }
        }
    }

    @SubscribeEvent
    public static void onRenderLevel(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_ENTITIES || RaijinCloudClient.activePlayers().isEmpty()) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null) {
            return;
        }
        float partialTick = event.getPartialTick().getGameTimeDeltaPartialTick(false);
        Vec3 camera = event.getCamera().getPosition();
        PoseStack poseStack = event.getPoseStack();
        MultiBufferSource.BufferSource buffers = minecraft.renderBuffers().bufferSource();
        RenderType renderType = RenderType.entityCutoutNoCull(CLOUD_TEXTURE);

        for (int id : RaijinCloudClient.activePlayers()) {
            Entity entity = minecraft.level.getEntity(id);
            if (!(entity instanceof Player player) || player.isRemoved()) {
                continue;
            }
            Vec3 pos = player.getPosition(partialTick);
            float yaw = Mth.rotLerp(partialTick, player.yBodyRotO, player.yBodyRot);
            float bob = Mth.sin((player.tickCount + partialTick) * 0.12F) * 0.03F;
            float unit = CLOUD_SCALE / 16.0F;
            int light = LevelRenderer.getLightColor(minecraft.level, BlockPos.containing(pos));

            poseStack.pushPose();
            poseStack.translate(pos.x - camera.x, pos.y - camera.y, pos.z - camera.z);
            poseStack.mulPose(Axis.YP.rotationDegrees(180.0F - yaw));
            poseStack.translate(-CLOUD_CENTER_X * unit, -CLOUD_TOP * unit + FEET_SINK + bob, -CLOUD_CENTER_Z * unit);
            poseStack.scale(-CLOUD_SCALE, -CLOUD_SCALE, CLOUD_SCALE);
            RaijinCloudModel.root().render(poseStack, buffers.getBuffer(renderType), light, OverlayTexture.NO_OVERLAY);
            poseStack.popPose();
        }
        buffers.endBatch(renderType);
    }
}