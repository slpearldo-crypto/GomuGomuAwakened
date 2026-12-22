
package com.gomu;

import net.fabricmc.fabric.api.network.ServerSidePacketRegistry;
import net.minecraft.server.network.ServerPlayerEntity;

public final class GomuNetworking {

    private GomuNetworking() {}

    public static void registerServer() {
        ServerSidePacketRegistry.INSTANCE.register(
            GomuGomuMod.ACTION_PACKET,
            (packetContext, attachedData) -> {
                final int skill = attachedData.readVarInt();
                final int charge = attachedData.readVarInt();

                packetContext.getTaskQueue().execute(() -> {
                    ServerPlayerEntity player =
                        (ServerPlayerEntity) packetContext.getPlayer();

                    GomuServerState.action(player, skill, charge);
                });
            }
        );
    }
}
