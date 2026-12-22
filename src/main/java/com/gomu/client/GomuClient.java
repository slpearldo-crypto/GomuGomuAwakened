package com.gomu.client;

import com.gomu.GomuGomuMod;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.network.ClientSidePacketRegistry;
import net.minecraft.client.options.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.PacketByteBuf;
import io.netty.buffer.Unpooled;
import org.lwjgl.glfw.GLFW;

public class GomuClient implements ClientModInitializer {
    private static KeyBinding gear, piston, stamp, bazooka, gatling, rocket;
    private static long pistonStart, bazookaStart, gatlingStart;
    private static boolean oldPiston, oldBazooka, oldGatling;
    private static int leftClickCooldown;

    @Override
    public void onInitializeClient() {
        gear = bind("key.gomu.gear", GLFW.GLFW_KEY_Y);
        piston = bind("key.gomu.piston", GLFW.GLFW_KEY_Z);
        stamp = bind("key.gomu.stamp", GLFW.GLFW_KEY_X);
        bazooka = bind("key.gomu.bazooka", GLFW.GLFW_KEY_C);
        gatling = bind("key.gomu.gatling", GLFW.GLFW_KEY_V);
        rocket = bind("key.gomu.rocket", GLFW.GLFW_KEY_F);

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;
            if (gear.wasPressed()) GearClient.toggle();
            if (stamp.wasPressed()) send(3, 0);
            if (rocket.wasPressed()) send(4, 0);

            boolean p = piston.isPressed();
            if (p && !oldPiston) pistonStart = System.currentTimeMillis();
            if (!p && oldPiston) send(1, charge(pistonStart, 5000));
            oldPiston = p;

            boolean b = bazooka.isPressed();
            if (b && !oldBazooka) bazookaStart = System.currentTimeMillis();
            if (!b && oldBazooka) send(2, charge(bazookaStart, 5000));
            oldBazooka = b;

            boolean g = gatling.isPressed();
            if (g && !oldGatling) gatlingStart = System.currentTimeMillis();
            if (!g && oldGatling) send(5, charge(gatlingStart, 10000));
            oldGatling = g;

            // Vanilla left click remains available; a later animation layer hooks attack input.
        });
    }

    private static KeyBinding bind(String name, int key) {
        return KeyBindingHelper.registerKeyBinding(new KeyBinding(name,
                InputUtil.Type.KEYSYM, key, "category.gomu"));
    }

    private static int charge(long start, int maxMs) {
        if (start == 0) return 0;
        return Math.min(100, (int)((System.currentTimeMillis() - start) * 100L / maxMs));
    }

    private static void send(int skill, int charge) {
        PacketByteBuf buf = new PacketByteBuf(Unpooled.buffer());
        buf.writeVarInt(skill);
        buf.writeVarInt(charge);

        ClientSidePacketRegistry.INSTANCE.sendToServer(
            GomuGomuMod.ACTION_PACKET, buf
        );
    }
}
