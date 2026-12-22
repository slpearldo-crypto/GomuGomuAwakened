package com.gomu;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.util.PacketByteBuf;
import io.netty.buffer.Unpooled;

public final class GomuNetworking {
    private GomuNetworking() {}

    public static void registerServer() {
        ServerPlayNetworking.registerGlobalReceiver(GomuGomuMod.ACTION_PACKET,
            (server, player, handler, buf, responseSender) -> {
                final int skill = buf.readVarInt();
                final int charge = buf.readVarInt();
                server.execute(() -> GomuServerState.action(player, skill, charge));
            });
    }
}
