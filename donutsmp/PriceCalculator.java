package com.vorax.module.donutsmp;
import com.vorax.core.*; import com.vorax.setting.DoubleSetting; import com.vorax.util.HudRenderer; import net.minecraft.client.gui.DrawContext;
public class PriceCalculator extends HudModule {
    private final DoubleSetting pricePerItem = add(new DoubleSetting("Price", 1000, 1, 1000000, 10)); private final DoubleSetting stackSize = add(new DoubleSetting("Amount", 64, 1, 64, 1));
    public PriceCalculator() { super("Price Calc", "Calculates price.", Category.DONUTSMP); } @Override public int getWidth() { return 120; } @Override public int getHeight() { return 30; }
    @Override public void render(DrawContext ctx) { HudRenderer.panel(ctx, this, getWidth(), getHeight()); HudRenderer.text(ctx, this, "Calc: " + (int)(double)stackSize.get() + "x", 6, 6, HudRenderer.HUD_TEXT_DIM); HudRenderer.text(ctx, this, "$" + String.format("%,.0f", pricePerItem.get() * stackSize.get()), 6, 16, 0xFF55FF55); }
}
