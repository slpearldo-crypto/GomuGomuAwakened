package com.gomu;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.util.Identifier;

public class GomuGomuMod implements ModInitializer {
    public static final String MOD_ID = "gomu";
    public static final Identifier ACTION_PACKET = new Identifier(MOD_ID, "action");

    @Override
    public void onInitialize() {
        ServerTickEvents.END_SERVER_TICK.register(server -> GomuServerState.tick(server));
        GomuNetworking.registerServer();
    }
}
