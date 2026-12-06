package com.vorax.module.client;
import com.vorax.core.*; import com.vorax.util.HudRenderer; import net.minecraft.client.gui.DrawContext;
public class MemoryDisplay extends HudModule {
    public MemoryDisplay() { super("Memory", "JVM Heap.", Category.CLIENT); } @Override public int getWidth() { return 70; } @Override public int getHeight() { return 10; }
    @Override public void render(DrawContext ctx) { Runtime rt = Runtime.getRuntime(); HudRenderer.line(ctx, this, "MEM: " + ((rt.totalMemory() - rt.freeMemory()) / (1024 * 1024)) + "MB"); }
}
