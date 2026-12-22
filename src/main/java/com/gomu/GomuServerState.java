package com.gomu;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public final class GomuServerState {
    private static final Map<UUID, Long> cooldowns = new HashMap<UUID, Long>();
    private GomuServerState() {}

    public static void tick(MinecraftServer server) {
        // Reserved for timed skills and charge state.
    }

    public static void action(ServerPlayerEntity player, int skill, int chargeTicks) {
        long now = player.world.getTime();
        Long until = cooldowns.get(player.getUuid());
        if (until != null && now < until) return;

        int charge = Math.max(0, Math.min(100, chargeTicks));
        double damage = 4.0 + charge * 0.12;
        double range = 5.0 + charge * 0.10;

        if (skill == 3) { // Stamp: area impact around the player
            Box area = player.getBoundingBox().expand(10.0);
            for (LivingEntity target : player.world.getEntitiesByClass(
                    LivingEntity.class, area, e -> e != player && e.isAlive())) {
                target.damage(net.minecraft.entity.damage.DamageSource.player(player), 8.0 + charge * 0.05);
            }
        } else if (skill == 1 || skill == 2) { // Piston / Bazooka: ray target
            Vec3d start = player.getCameraPosVec(1.0F);
            Vec3d direction = player.getRotationVec(1.0F);
            Vec3d end = start.add(direction.multiply(range));
            Box search = player.getBoundingBox().stretch(direction.multiply(range)).expand(1.5);
            LivingEntity nearest = null;
            double best = range * range;
            for (LivingEntity target : player.world.getEntitiesByClass(
                    LivingEntity.class, search, e -> e != player && e.isAlive())) {
                double d = target.squaredDistanceTo(player);
                if (d < best) { best = d; nearest = target; }
            }
            if (nearest != null) {
                nearest.damage(net.minecraft.entity.damage.DamageSource.player(player),
                        skill == 2 ? damage * 1.6 : damage);
            }
        }
        cooldowns.put(player.getUuid(), now + 8);
    }
}
