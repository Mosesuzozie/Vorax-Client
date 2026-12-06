package com.vorax.module.movement;
import com.vorax.core.*; import com.vorax.util.HudRenderer; import net.minecraft.client.MinecraftClient; import net.minecraft.client.gui.DrawContext;
public class SpeedDisplay extends HudModule {
    public SpeedDisplay() { super("Speed", "Blocks/sec.", Category.MOVEMENT); } @Override public int getWidth() { return 70; } @Override public int getHeight() { return 10; }
    @Override public void render(DrawContext ctx) { var p = MinecraftClient.getInstance().player; if (p == null) return; double dx = p.getX() - p.prevX, dz = p.getZ() - p.prevZ; HudRenderer.line(ctx, this, String.format("%.2f b/s", Math.sqrt(dx * dx + dz * dz) * 20.0)); }
}
