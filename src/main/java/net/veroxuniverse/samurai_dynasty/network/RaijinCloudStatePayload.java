package net.veroxuniverse.samurai_dynasty.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.veroxuniverse.samurai_dynasty.SamuraiDynastyMod;
import org.jetbrains.annotations.NotNull;

public record RaijinCloudStatePayload(int entityId, boolean active, float energy) implements CustomPacketPayload {

    public static final Type<RaijinCloudStatePayload> TYPE = new Type<>(
            ResourceLocation.fromNamespaceAndPath(SamuraiDynastyMod.MOD_ID, "raijin_cloud_state"));

    public static final StreamCodec<ByteBuf, RaijinCloudStatePayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, RaijinCloudStatePayload::entityId,
            ByteBufCodecs.BOOL, RaijinCloudStatePayload::active,
            ByteBufCodecs.FLOAT, RaijinCloudStatePayload::energy,
            RaijinCloudStatePayload::new);

    @Override
    public @NotNull Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
