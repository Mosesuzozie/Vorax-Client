package com.vorax.module.mace;
import com.vorax.core.*; import com.vorax.util.HudRenderer; import net.minecraft.client.MinecraftClient; import net.minecraft.client.gui.DrawContext;
public class MaceFallDistance extends HudModule {
    public MaceFallDistance() { super("Mace Fall", "Fall distance.", Category.MACE); } @Override public int getWidth() { return 80; } @Override public int getHeight() { return 10; }
    @Override public void render(DrawContext ctx) { MinecraftClient mc = MinecraftClient.getInstance(); if (mc.player == null || mc.player.fallDistance <= 0) return; HudRenderer.line(ctx, this, String.format("Fall: %.2f", mc.player.fallDistance)); }
}
