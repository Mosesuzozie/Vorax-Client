package com.vorax.module.combat;
import com.vorax.core.*; import com.vorax.setting.DoubleSetting; import com.vorax.util.RotationUtil; import net.minecraft.client.MinecraftClient; import net.minecraft.entity.Entity; import net.minecraft.entity.player.PlayerEntity;
public class AimAssist extends Module {
    private final DoubleSetting range = add(new DoubleSetting("Range", 4.0, 3.0, 6.0, 0.1)); private final DoubleSetting speed = add(new DoubleSetting("Speed", 5.0, 1.0, 15.0, 0.5));
    public AimAssist() { super("AimAssist", "Crosshair lock.", Category.COMBAT); }
    @Override public void onTick() {
        MinecraftClient mc = MinecraftClient.getInstance(); if (mc.player == null || mc.world == null) return;
        Entity target = null; double closest = Double.MAX_VALUE;
        for (Entity e : mc.world.getEntities()) {
            if (e == mc.player || !(e instanceof PlayerEntity) || !e.isAlive()) continue; double dist = mc.player.distanceTo(e); if (dist > range.get()) continue; if (dist < closest) { closest = dist; target = e; }
        }
        if (target != null) { float[] rots = RotationUtil.getRotationsTo(target); RotationUtil.smoothLook(rots[0], rots[1], (float) (speed.get() * 0.5)); }
    }
}
