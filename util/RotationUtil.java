package com.vorax.util;
import net.minecraft.client.MinecraftClient; import net.minecraft.entity.Entity; import net.minecraft.util.math.MathHelper; import net.minecraft.util.math.Vec3d;
public final class RotationUtil {
    public static float[] getRotationsTo(Entity target) {
        MinecraftClient mc = MinecraftClient.getInstance(); Vec3d eyes = mc.player.getEyePos(); Vec3d targetPos = target.getBoundingBox().getCenter();
        double dx = targetPos.x - eyes.x, dy = targetPos.y - eyes.y, dz = targetPos.z - eyes.z, dist = Math.sqrt(dx * dx + dz * dz);
        float yaw = (float) (Math.toDegrees(Math.atan2(dz, dx)) - 90f), pitch = (float) -Math.toDegrees(Math.atan2(dy, dist)); return new float[]{yaw, pitch};
    }
    public static void smoothLook(float targetYaw, float targetPitch, float speed) {
        MinecraftClient mc = MinecraftClient.getInstance(); if (mc.player == null) return;
        float yawDiff = MathHelper.wrapDegrees(targetYaw - mc.player.getYaw()), pitchDiff = MathHelper.wrapDegrees(targetPitch - mc.player.getPitch());
        mc.player.setYaw(mc.player.getYaw() + MathHelper.clamp(yawDiff, -speed, speed)); mc.player.setPitch(mc.player.getPitch() + MathHelper.clamp(pitchDiff, -speed, speed));
    }
}
