package com.vorax.module.movement;
import com.vorax.core.*; import net.minecraft.client.MinecraftClient;
public class Sprint extends Module {
    public Sprint() { super("Sprint", "Auto sprints.", Category.MOVEMENT); }
    @Override public void onTick() { MinecraftClient mc = MinecraftClient.getInstance(); if (mc.player != null && mc.options.forwardKey.isPressed() && !mc.player.isSneaking() && mc.player.getHungerManager().getFoodLevel() > 6) mc.player.setSprinting(true); }
}
