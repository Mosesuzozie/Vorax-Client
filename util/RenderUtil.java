package com.vorax.util;
import net.minecraft.client.MinecraftClient; import net.minecraft.client.gui.DrawContext;
public final class RenderUtil {
    public static final int ACCENT = 0xFFC8102E, ACCENT_DIM = 0xFF7A0A1C, BG = 0xFF0B0B0D, PANEL = 0xFF141417, PANEL_HI = 0xFF1C1C21, BORDER = 0xFF2A2A31, TEXT = 0xFFEDEDED, TEXT_DIM = 0xFF8A8A93;
    public static void rect(DrawContext ctx, int x, int y, int w, int h, int color) { ctx.fill(x, y, x + w, y + h, color); }
    public static void rounded(DrawContext ctx, int x, int y, int w, int h, int r, int color) {
        if (w <= 0 || h <= 0) return; r = Math.min(r, Math.min(w, h) / 2);
        for (int i = 0; i < r; i++) {
            int dx = r - (int) Math.sqrt((double) r * r - (double) (r - i - 1) * (r - i - 1));
            rect(ctx, x + dx, y + i, w - dx * 2, 1, color); rect(ctx, x + dx, y + h - i - 1, w - dx * 2, 1, color);
        } if (h - 2 * r > 0) rect(ctx, x, y + r, w, h - 2 * r, color);
    }
    public static void panel(DrawContext ctx, int x, int y, int w, int h, int r, int fill, int border) { rounded(ctx, x, y, w, h, r, border); rounded(ctx, x + 1, y + 1, w - 2, h - 2, Math.max(0, r - 1), fill); }
    public static void text(DrawContext ctx, String s, int x, int y, int color) { ctx.drawText(MinecraftClient.getInstance().textRenderer, s, x, y, color, false); }
    public static void textShadow(DrawContext ctx, String s, int x, int y, int color) { ctx.drawText(MinecraftClient.getInstance().textRenderer, s, x, y, color, true); }
    public static String trim(String s, int maxWidth) { return MinecraftClient.getInstance().textRenderer.trimToWidth(s, maxWidth); }
    public static int textWidth(String s) { return MinecraftClient.getInstance().textRenderer.getWidth(s); }
}
