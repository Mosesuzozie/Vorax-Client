package com.vorax.module.client;
import com.vorax.core.*; import com.vorax.data.CombatStats; import com.vorax.util.HudRenderer; import net.minecraft.client.MinecraftClient; import net.minecraft.client.gui.DrawContext; import net.minecraft.client.network.PlayerListEntry;
public class InfoHud extends HudModule {
    public InfoHud() { super("Info HUD", "Account, FPS, Ping, Session.", Category.CLIENT); } @Override public int getWidth() { return 140; } @Override public int getHeight() { return 34; }
    @Override public void render(DrawContext ctx) {
        HudRenderer.panel(ctx, this, getWidth(), getHeight()); MinecraftClient mc = MinecraftClient.getInstance(); if (mc.player == null) return;
        int ping = 0; PlayerListEntry entry = mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid()); if (entry != null) ping = entry.getLatency();
        long s = CombatStats.sessionSeconds(); String time = String.format("%02d:%02d", s / 60, s % 60);
        HudRenderer.text(ctx, this, mc.getSession().getUsername(), 8, 6, 0xFF55FF55); HudRenderer.text(ctx, this, mc.getCurrentFps() + "fps", 8, 18, HudRenderer.HUD_TEXT_DIM);
        HudRenderer.text(ctx, this, ping + "ms", 50, 18, HudRenderer.HUD_TEXT_DIM); HudRenderer.text(ctx, this, time, 95, 18, HudRenderer.HUD_TEXT_DIM);
    }
}
