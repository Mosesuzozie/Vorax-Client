package com.vorax.module.client;
import com.vorax.core.*; import com.vorax.data.CpsTracker; import com.vorax.util.HudRenderer; import net.minecraft.client.gui.DrawContext;
public class CpsDisplay extends HudModule {
    public CpsDisplay() { super("CPS", "Clicks per second.", Category.CLIENT); } @Override public int getWidth() { return 50; } @Override public int getHeight() { return 10; }
    @Override public void render(DrawContext ctx) { HudRenderer.line(ctx, this, "CPS: " + CpsTracker.cps(false)); }
}
