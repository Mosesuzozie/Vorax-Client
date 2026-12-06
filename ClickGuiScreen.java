package com.vorax.gui;
import com.vorax.core.*; import com.vorax.util.RenderUtil; import net.minecraft.client.MinecraftClient; import net.minecraft.client.gui.DrawContext; import net.minecraft.client.gui.screen.Screen; import net.minecraft.text.Text; import org.lwjgl.glfw.GLFW; import java.util.List;
public class ClickGuiScreen extends Screen {
    private static final int W = 620, H = 400, SIDEBAR = 120, ROW_H = 40;
    private Category category = Category.COMBAT; private String search = ""; private int scroll = 0;
    public ClickGuiScreen() { super(Text.literal("VØRAX")); } @Override public boolean shouldPause() { return false; }
    @Override public void render(DrawContext ctx, int mx, int my, float delta) {
        int x0 = (width - W) / 2, y0 = (height - H) / 2;
        RenderUtil.panel(ctx, x0, y0, W, H, 10, RenderUtil.BG, RenderUtil.BORDER); RenderUtil.rect(ctx, x0, y0, SIDEBAR, H, 0xFF0F0F12);
        RenderUtil.textShadow(ctx, "VØRAX", x0 + 16, y0 + 16, RenderUtil.ACCENT);
        int catY = y0 + 60;
        for (Category c : Category.values()) {
            boolean sel = c == category;
            if (sel) { RenderUtil.rect(ctx, x0, catY, SIDEBAR, 24, 0xFF1C1C21); RenderUtil.rect(ctx, x0, catY, 2, 24, RenderUtil.ACCENT); }
            RenderUtil.text(ctx, c.label, x0 + 20, catY + 8, sel ? RenderUtil.TEXT : RenderUtil.TEXT_DIM); catY += 24;
        }
        int contentX = x0 + SIDEBAR, listX = contentX + 20, listY = y0 + 50, listW = W - SIDEBAR - 40, listH = H - 70;
        RenderUtil.rounded(ctx, contentX + 20, y0 + 15, 200, 20, 6, 0xFF1A1A1F); RenderUtil.text(ctx, search.isEmpty() ? "Search..." : search, contentX + 30, y0 + 21, RenderUtil.TEXT_DIM);
        RenderUtil.text(ctx, MinecraftClient.getInstance().getSession().getUsername(), x0 + W - 70, y0 + 21, RenderUtil.TEXT);
        RenderUtil.textShadow(ctx, category.label + " Modules", listX, listY - 20, RenderUtil.TEXT);
        List<Module> mods = search.isEmpty() ? ModuleManager.byCategory(category) : ModuleManager.search(search);
        int rowY = listY - scroll; ctx.enableScissor(listX, listY, listX + listW, listY + listH);
        for (Module m : mods) {
            RenderUtil.rounded(ctx, listX, rowY, listW, ROW_H - 4, 6, 0xFF141417);
            RenderUtil.text(ctx, m.getName(), listX + 12, rowY + 8, RenderUtil.TEXT); RenderUtil.text(ctx, m.getDescription(), listX + 12, rowY + 20, RenderUtil.TEXT_DIM);
            int sx = listX + listW - 36, sy = rowY + 12; RenderUtil.rounded(ctx, sx, sy, 24, 12, 6, m.isEnabled() ? RenderUtil.ACCENT : 0xFF2A2A31);
            RenderUtil.rounded(ctx, m.isEnabled() ? sx + 14 : sx + 2, sy + 2, 8, 8, 4, 0xFFFFFFFF); rowY += ROW_H;
        } ctx.disableScissor();
    }
    @Override public boolean mouseClicked(double mx, double my, int button) {
        int x0 = (width - W) / 2, y0 = (height - H) / 2, catY = y0 + 60;
        for (Category c : Category.values()) { if (mx >= x0 && mx < x0 + SIDEBAR && my >= catY && my < catY + 24) { category = c; scroll = 0; return true; } catY += 24; }
        int listX = x0 + SIDEBAR + 20, listY = y0 + 50, listW = W - SIDEBAR - 40, listH = H - 70;
        if (mx >= listX && mx < listX + listW && my >= listY && my < listY + listH) {
            int rowY = listY - scroll;
            for (Module m : (search.isEmpty() ? ModuleManager.byCategory(category) : ModuleManager.search(search))) {
                if (my >= rowY && my < rowY + ROW_H - 4) { if (mx >= listX + listW - 40) m.toggle(); return true; } rowY += ROW_H;
            }
        } return super.mouseClicked(mx, my, button);
    }
    @Override public boolean mouseScrolled(double mx, double my, double h, double v) { scroll = Math.max(0, scroll - (int) (v * 20)); return true; }
    @Override public boolean keyPressed(int key, int sc, int mods) { if (key == GLFW.GLFW_KEY_RIGHT_SHIFT || key == GLFW.GLFW_KEY_ESCAPE) { close(); return true; } return super.keyPressed(key, sc, mods); }
}
