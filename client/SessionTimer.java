package com.vorax.module.client;
import com.vorax.core.*; import com.vorax.data.CombatStats; import com.vorax.util.HudRenderer; import net.minecraft.client.gui.DrawContext;
public class SessionTimer extends HudModule {
    public SessionTimer() { super("Session", "Time since launch.", Category.CLIENT); } @Override public int getWidth() { return 70; } @Override public int getHeight() { return 10; }
    @Override public void render(DrawContext ctx) { long s = CombatStats.sessionSeconds(); HudRenderer.line(ctx, this, String.format("TIME: %02d:%02d", s / 60, s % 60)); }
}
