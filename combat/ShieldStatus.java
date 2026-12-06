package com.vorax.module.combat;
import com.vorax.core.*; import com.vorax.util.HudRenderer; import com.vorax.util.RenderUtil; import net.minecraft.client.MinecraftClient; import net.minecraft.client.gui.DrawContext; import net.minecraft.item.Items; import net.minecraft.item.ItemStack;
public class ShieldStatus extends HudModule {
    public ShieldStatus() { super("Shield Status", "Durability.", Category.COMBAT); } @Override public int getWidth() { return 100; } @Override public int getHeight() { return 20; }
    @Override public void render(DrawContext ctx) {
        MinecraftClient mc = MinecraftClient.getInstance(); if (mc.player == null) return; ItemStack shield = mc.player.getActiveItem();
        if (shield.isEmpty() || !shield.isOf(Items.SHIELD)) { shield = mc.player.getOffHandStack().isOf(Items.SHIELD) ? mc.player.getOffHandStack() : mc.player.getMainHandStack(); if (!shield.isOf(Items.SHIELD)) return; }
        HudRenderer.panel(ctx, this, getWidth(), getHeight()); int maxDur = shield.getMaxDamage(), dur = maxDur - shield.getDamage(); float pct = (float) dur / maxDur;
        String status = mc.player.isUsingItem() ? "BLOCKING" : "READY"; HudRenderer.text(ctx, this, "Shield: " + status, 6, 6, mc.player.isUsingItem() ? 0xFF55FF55 : HudRenderer.HUD_TEXT);
        RenderUtil.rect(ctx, x() + 6, y() + 18, 88, 4, 0xFF222222); RenderUtil.rect(ctx, x() + 6, y() + 18, (int)(88 * pct), 4, pct > 0.3 ? 0xFFC8102E : 0xFFFF5555);
    }
}
