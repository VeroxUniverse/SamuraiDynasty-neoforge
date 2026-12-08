package net.veroxuniverse.samurai_dynasty.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import org.jetbrains.annotations.NotNull;

public record RaijinCloudTogglePayload() implements CustomPacketPayload {

    public static final Type<RaijinCloudTogglePayload> TYPE = new Type<>(
            ResourceLocation.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID, "raijin_cloud_toggle"));

    public static final StreamCodec<ByteBuf, RaijinCloudTogglePayload> STREAM_CODEC =
            StreamCodec.unit(new RaijinCloudTogglePayload());

    @Override
    public @NotNull Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
