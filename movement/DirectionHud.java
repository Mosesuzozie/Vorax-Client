package com.vorax.module.movement;
import com.vorax.core.*; import com.vorax.util.HudRenderer; import net.minecraft.client.MinecraftClient; import net.minecraft.client.gui.DrawContext; import net.minecraft.util.math.MathHelper;
public class DirectionHud extends HudModule {
    public DirectionHud() { super("Direction", "Compass.", Category.MOVEMENT); } @Override public int getWidth() { return 50; } @Override public int getHeight() { return 10; }
    @Override public void render(DrawContext ctx) { var p = MinecraftClient.getInstance().player; if (p == null) return; float y = MathHelper.wrapDegrees(p.getYaw()); String d = y >= -45 && y < 45 ? "S" : y >= 45 && y < 135 ? "W" : y >= -135 && y < -45 ? "E" : "N"; HudRenderer.line(ctx, this, "Dir: " + d); }
}
