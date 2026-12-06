package com.vorax.util;
import com.vorax.core.HudModule; import net.minecraft.client.MinecraftClient; import net.minecraft.client.gui.DrawContext; import net.minecraft.client.font.TextRenderer;
public final class HudRenderer {
    public static final int HUD_BG = 0xB00B0B0D, HUD_BORDER = 0xFFC8102E, HUD_TEXT = 0xFFFFFFFF, HUD_TEXT_DIM = 0xFFAAAAAA;
    public static void panel(DrawContext ctx, HudModule module, int width, int height) {
        var m = ctx.getMatrices(); m.push(); m.translate(module.x(), module.y(), 0); m.scale(module.scale.get().floatValue(), module.scale.get().floatValue(), 1f);
        if (module.background.get()) { RenderUtil.rounded(ctx, 0, 0, width, height, 6, HUD_BG); RenderUtil.rounded(ctx, 0, 0, width, 2, 1, HUD_BORDER); } m.pop();
    }
    public static void text(DrawContext ctx, HudModule module, String text, int x, int y, int color) {
        var m = ctx.getMatrices(); m.push(); m.translate(module.x(), module.y(), 0); m.scale(module.scale.get().floatValue(), module.scale.get().floatValue(), 1f);
        TextRenderer tr = MinecraftClient.getInstance().textRenderer; ctx.drawText(tr, text, x, y, color, true); m.pop();
    }
    public static void line(DrawContext ctx, HudModule module, String text) {
        var m = ctx.getMatrices(); m.push(); m.translate(module.x(), module.y(), 0); m.scale(module.scale.get().floatValue(), module.scale.get().floatValue(), 1f);
        int w = MinecraftClient.getInstance().textRenderer.getWidth(text), h = MinecraftClient.getInstance().textRenderer.fontHeight;
        if (module.background.get()) RenderUtil.rounded(ctx, -2, -2, w + 4, h + 4, 3, HUD_BG);
        ctx.drawText(MinecraftClient.getInstance().textRenderer, text, 0, 0, module.color.argb(), true); m.pop();
    }
}
