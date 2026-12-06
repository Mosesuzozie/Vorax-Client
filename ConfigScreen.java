package com.vorax.gui;
import com.vorax.config.ConfigManager; import com.vorax.util.RenderUtil; import net.minecraft.client.gui.DrawContext; import net.minecraft.client.gui.screen.Screen; import net.minecraft.text.Text; import org.lwjgl.glfw.GLFW; import java.util.List;
public class ConfigScreen extends Screen {
    private static final int W = 300, H = 250; private int scroll = 0;
    public ConfigScreen() { super(Text.literal("Configs")); } @Override public boolean shouldPause() { return false; }
    @Override public void render(DrawContext ctx, int mx, int my, float delta) {
        ctx.fill(0, 0, width, height, 0x88000000); int x0 = (width - W) / 2, y0 = (height - H) / 2;
        RenderUtil.panel(ctx, x0, y0, W, H, 8, RenderUtil.BG, RenderUtil.BORDER); RenderUtil.textShadow(ctx, "Configs", x0 + 16, y0 + 16, RenderUtil.ACCENT); RenderUtil.text(ctx, "Current: " + ConfigManager.current(), x0 + 16, y0 + 30, RenderUtil.TEXT_DIM);
        List<String> configs = ConfigManager.list(); int listY = y0 + 50 - scroll; ctx.enableScissor(x0, y0 + 50, x0 + W, y0 + H - 40);
        for (String config : configs) {
            boolean hover = mx >= x0 + 10 && mx < x0 + W - 10 && my >= listY && my < listY + 24; RenderUtil.rounded(ctx, x0 + 10, listY, W - 20, 24, 4, hover ? 0xFF1C1C21 : 0xFF141417);
            RenderUtil.text(ctx, config, x0 + 20, listY + 8, config.equals(ConfigManager.current()) ? RenderUtil.ACCENT : RenderUtil.TEXT); RenderUtil.text(ctx, "Load", x0 + W - 80, listY + 8, 0xFF55FF55); RenderUtil.text(ctx, "X", x0 + W - 30, listY + 8, 0xFFFF5555); listY += 28;
        } ctx.disableScissor(); RenderUtil.rounded(ctx, x0 + 10, y0 + H - 30, W - 20, 20, 4, RenderUtil.ACCENT_DIM); RenderUtil.text(ctx, "Save Current Config", x0 + W / 2 - RenderUtil.textWidth("Save Current Config") / 2, y0 + H - 24, RenderUtil.TEXT);
    }
    @Override public boolean mouseClicked(double mx, double my, int button) {
        int x0 = (width - W) / 2, y0 = (height - H) / 2; if (mx >= x0 + 10 && mx < x0 + W - 10 && my >= y0 + H - 30 && my < y0 + H - 10) { ConfigManager.save(); return true; }
        int listY = y0 + 50 - scroll;
        for (String config : ConfigManager.list()) {
            if (mx >= x0 + 10 && mx < x0 + W - 10 && my >= listY && my < listY + 24) { if (mx > x0 + W - 45) ConfigManager.delete(config); else if (mx > x0 + W - 90) ConfigManager.load(config); return true; } listY += 28;
        } return super.mouseClicked(mx, my, button);
    }
    @Override public boolean mouseScrolled(double mx, double my, double h, double v) { scroll = Math.max(0, scroll - (int) (v * 20)); return true; }
    @Override public boolean keyPressed(int key, int sc, int mods) { if (key == GLFW.GLFW_KEY_ESCAPE) { close(); return true; } return super.keyPressed(key, sc, mods); }
}
