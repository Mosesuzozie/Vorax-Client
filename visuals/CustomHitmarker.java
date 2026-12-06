package com.vorax.module.visuals;
import com.vorax.core.*; import com.vorax.util.RenderUtil; import net.minecraft.client.MinecraftClient; import net.minecraft.client.gui.DrawContext; import com.vorax.setting.ColorSetting; import com.vorax.setting.DoubleSetting;
public class CustomHitmarker extends Module {
    private final ColorSetting color = add(new ColorSetting("Color", 0xFFFFFFFF)); private final DoubleSetting size = add(new DoubleSetting("Size", 10.0, 4.0, 20.0, 1.0)); private long lastHitTime = 0;
    public CustomHitmarker() { super("Custom Hitmarker", "Hit flash.", Category.VISUALS); } public void onHit() { lastHitTime = System.currentTimeMillis(); }
    public void render(DrawContext ctx) {
        if (!isEnabled()) return; long t = System.currentTimeMillis() - lastHitTime; if (t > 250) return; MinecraftClient mc = MinecraftClient.getInstance(); int cx = mc.getWindow().getScaledWidth() / 2, cy = mc.getWindow().getScaledHeight() / 2;
        int a = (int) ((1.0f - (t / 250.0f)) * 255) << 24, rc = (color.argb() & 0x00FFFFFF) | a, s = (int) (double) size.get();
        RenderUtil.rect(ctx, cx - s, cy - s, 2, 2, rc); RenderUtil.rect(ctx, cx + s - 2, cy - s, 2, 2, rc); RenderUtil.rect(ctx, cx - s, cy + s - 2, 2, 2, rc); RenderUtil.rect(ctx, cx + s - 2, cy + s - 2, 2, 2, rc);
    }
}
