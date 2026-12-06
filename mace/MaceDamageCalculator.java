package com.vorax.module.mace;
import com.vorax.core.*; import com.vorax.util.HudRenderer; import net.minecraft.client.MinecraftClient; import net.minecraft.client.gui.DrawContext; import net.minecraft.item.Items;
public class MaceDamageCalculator extends HudModule {
    public MaceDamageCalculator() { super("Mace Damage", "Smash damage.", Category.MACE); } @Override public int getWidth() { return 120; } @Override public int getHeight() { return 20; }
    @Override public void render(DrawContext ctx) {
        MinecraftClient mc = MinecraftClient.getInstance(); if (mc.player == null || !mc.player.getMainHandStack().isOf(Items.MACE)) return;
        float fall = mc.player.fallDistance, total = 6.0f + (fall > 1.5f ? (fall - 1.5f) * 4.0f : 0.0f);
        HudRenderer.panel(ctx, this, getWidth(), getHeight()); HudRenderer.text(ctx, this, "Fall: " + String.format("%.1f", fall) + "m", 6, 6, HudRenderer.HUD_TEXT_DIM); HudRenderer.text(ctx, this, String.format("Dmg: %.1f", total), 6, 16, total > 20 ? 0xFFFF5555 : HudRenderer.HUD_TEXT);
    }
}
