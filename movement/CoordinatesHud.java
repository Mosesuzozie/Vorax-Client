package com.vorax.module.movement;
import com.vorax.core.*; import com.vorax.util.HudRenderer; import net.minecraft.client.MinecraftClient; import net.minecraft.client.gui.DrawContext;
public class CoordinatesHud extends HudModule {
    public CoordinatesHud() { super("Coords", "X Y Z.", Category.MOVEMENT); } @Override public int getWidth() { return 100; } @Override public int getHeight() { return 10; }
    @Override public void render(DrawContext ctx) { var p = MinecraftClient.getInstance().player; if (p == null) return; HudRenderer.line(ctx, this, String.format("X %.1f Z %.1f", p.getX(), p.getZ())); }
}
