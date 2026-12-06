package com.vorax.module.combat;
import com.vorax.core.*; import com.vorax.data.CombatStats; import com.vorax.util.HudRenderer; import net.minecraft.client.gui.DrawContext;
public class TotemPopCounter extends HudModule {
    public TotemPopCounter() { super("Totem Pop", "Totems popped.", Category.COMBAT); } @Override public int getWidth() { return 80; } @Override public int getHeight() { return 10; }
    @Override public void render(DrawContext ctx) { HudRenderer.line(ctx, this, "Pops: " + CombatStats.totemPops); }
}
