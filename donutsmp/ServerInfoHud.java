package com.vorax.module.donutsmp;
import com.vorax.core.*; import com.vorax.data.ServerStats; import com.vorax.util.HudRenderer; import net.minecraft.client.MinecraftClient; import net.minecraft.client.gui.DrawContext;
public class ServerInfoHud extends HudModule {
    public ServerInfoHud() { super("Server Info", "TPS/Ping.", Category.DONUTSMP); } @Override public int getWidth() { return 100; } @Override public int getHeight() { return 26; }
    @Override public void render(DrawContext ctx) {
        HudRenderer.panel(ctx, this, getWidth(), getHeight()); MinecraftClient mc = MinecraftClient.getInstance(); if (mc.player == null) return;
        int tpsColor = ServerStats.tps > 18 ? 0xFF55FF55 : ServerStats.tps > 15 ? 0xFFFFFF55 : 0xFFFF5555; HudRenderer.text(ctx, this, String.format("TPS: %.1f", ServerStats.tps), 6, 6, tpsColor);
        int ping = 0; var entry = mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid()); if (entry != null) ping = entry.getLatency(); HudRenderer.text(ctx, this, "Ping: " + ping + "ms", 50, 6, HudRenderer.HUD_TEXT_DIM); HudRenderer.text(ctx, this, "Bal: N/A", 6, 16, 0xFF55FF55);
    }
}
