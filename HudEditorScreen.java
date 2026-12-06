package com.vorax.gui;
import com.vorax.config.ConfigManager; import com.vorax.core.HudModule; import com.vorax.core.Module; import com.vorax.core.ModuleManager; import com.vorax.util.RenderUtil;
import net.minecraft.client.gui.DrawContext; import net.minecraft.client.gui.screen.Screen; import net.minecraft.text.Text;
public class HudEditorScreen extends Screen {
    private HudModule dragging = null; private int dragOffsetX, dragOffsetY;
    public HudEditorScreen() { super(Text.literal("VØRAX HUD Editor")); } @Override public boolean shouldPause() { return false; }
    @Override public void render(DrawContext ctx, int mx, int my, float delta) {
        ctx.fill(0, 0, width, height, 0x50000000); RenderUtil.textShadow(ctx, "VØRAX HUD EDITOR", 10, 10, RenderUtil.ACCENT); RenderUtil.text(ctx, "Drag to position • Right-Click to reset", 10, 24, RenderUtil.TEXT_DIM);
        for (Module m : ModuleManager.all()) {
            if (m instanceof HudModule h && h.isEnabled()) {
                RenderUtil.rounded(ctx, h.x() - 2, h.y() - 2, h.getWidth() + 4, h.getHeight() + 4, 4, 0x33C8102E); RenderUtil.rect(ctx, h.x(), h.y(), h.getWidth(), h.getHeight(), 0x11FFFFFF);
                try { h.render(ctx); } catch (Exception ignored) {}
            }
        } super.render(ctx, mx, my, delta);
    }
    @Override public boolean mouseClicked(double mx, double my, int button) {
        if (button == 1) { for (Module m : ModuleManager.all()) if (m instanceof HudModule h && h.isEnabled() && mx >= h.x() && mx <= h.x() + h.getWidth() && my >= h.y() && my <= h.y() + h.getHeight()) { h.posX.set(10.0); h.posY.set(10.0); return true; } return true; }
        if (button == 0) { for (Module m : ModuleManager.all()) if (m instanceof HudModule h && h.isEnabled() && mx >= h.x() && mx <= h.x() + h.getWidth() && my >= h.y() && my <= h.y() + h.getHeight()) { dragging = h; dragOffsetX = (int) (mx - h.x()); dragOffsetY = (int) (my - h.y()); return true; } }
        return super.mouseClicked(mx, my, button);
    }
    @Override public boolean mouseDragged(double mx, double my, int button, double dx, double dy) { if (dragging != null) { dragging.posX.set(mx - dragOffsetX); dragging.posY.set(my - dragOffsetY); return true; } return super.mouseDragged(mx, my, button, dx, dy); }
    @Override public boolean mouseReleased(double mx, double my, int button) { if (dragging != null) { dragging = null; ConfigManager.save(); return true; } return super.mouseReleased(mx, my, button); }
}
