package com.vorax.module.combat;
import com.vorax.core.*; import com.vorax.util.RenderUtil; import com.vorax.setting.DoubleSetting; import net.minecraft.client.MinecraftClient; import net.minecraft.client.gui.DrawContext;
public class LowHealthWarning extends Module {
    private final DoubleSetting threshold = add(new DoubleSetting("Threshold", 10.0, 1.0, 20.0, 1.0));
    public LowHealthWarning() { super("Low Health", "Screen flash.", Category.COMBAT); }
    public void renderOverlay(DrawContext ctx) {
        if (!isEnabled()) return; MinecraftClient mc = MinecraftClient.getInstance(); if (mc.player == null || mc.player.getHealth() > threshold.get()) return;
        float pulse = (float) (Math.sin(System.currentTimeMillis() / 150.0) * 0.5 + 0.5); int alpha = (int) (pulse * 0x60), w = mc.getWindow().getScaledWidth(), h = mc.getWindow().getScaledHeight(), color = (alpha << 24) | 0xFF0000;
        RenderUtil.rect(ctx, 0, 0, w, 4, color); RenderUtil.rect(ctx, 0, h - 4, w, 4, color); RenderUtil.rect(ctx, 0, 0, 4, h, color); RenderUtil.rect(ctx, w - 4, 0, 4, h, color);
    }
}
