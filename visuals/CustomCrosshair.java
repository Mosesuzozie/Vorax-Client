package com.vorax.module.visuals;
import com.vorax.core.*; import com.vorax.setting.*; import com.vorax.util.RenderUtil; import net.minecraft.client.MinecraftClient; import net.minecraft.client.gui.DrawContext;
public class CustomCrosshair extends Module {
    public enum Shape { CROSS, CIRCLE, DOT }
    private final EnumSetting<Shape> shape = add(new EnumSetting<>("Shape", Shape.CROSS)); private final ColorSetting color = add(new ColorSetting("Color", 0xFFFFFFFF)); private final DoubleSetting gap = add(new DoubleSetting("Gap", 3.0, 0.0, 10.0, 1.0)); private final DoubleSetting length = add(new DoubleSetting("Length", 6.0, 2.0, 15.0, 1.0));
    public CustomCrosshair() { super("Custom Crosshair", "Replaces crosshair.", Category.VISUALS); }
    public void render(DrawContext ctx) {
        MinecraftClient mc = MinecraftClient.getInstance(); int cx = mc.getWindow().getScaledWidth() / 2, cy = mc.getWindow().getScaledHeight() / 2, c = color.argb(), g = (int) (double) gap.get(), l = (int) (double) length.get();
        if (shape.get() == Shape.DOT) { RenderUtil.rect(ctx, cx - 1, cy - 1, 2, 2, c); return; }
        if (shape.get() == Shape.CROSS) { RenderUtil.rect(ctx, cx, cy - g - l, 1, l, c); RenderUtil.rect(ctx, cx, cy + g, 1, l, c); RenderUtil.rect(ctx, cx - g - l, cy, l, 1, c); RenderUtil.rect(ctx, cx + g, cy, l, 1, c); }
    }
}
