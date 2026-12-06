package com.vorax.module.combat;
import com.vorax.core.*; import com.vorax.util.HudRenderer; import com.vorax.util.RenderUtil; import net.minecraft.client.MinecraftClient; import net.minecraft.client.gui.DrawContext; import net.minecraft.entity.LivingEntity;
public class TargetHud extends HudModule {
    public TargetHud() { super("Target HUD", "Target info.", Category.COMBAT); } @Override public int getWidth() { return 120; } @Override public int getHeight() { return 36; }
    @Override public void render(DrawContext ctx) {
        LivingEntity target = MinecraftClient.getInstance().targetedEntity instanceof LivingEntity le ? le : null; if (target == null || !target.isAlive()) return;
        HudRenderer.panel(ctx, this, getWidth(), getHeight()); RenderUtil.rect(ctx, x() + 6, y() + 6, 24, 24, 0xFF444444);
        HudRenderer.text(ctx, this, target.getName().getString(), 36, 6, HudRenderer.HUD_TEXT); float hp = target.getHealth(), max = target.getMaxHealth(), pct = Math.max(0, Math.min(1, hp / max));
        RenderUtil.rect(ctx, x() + 36, y() + 20, 76, 6, 0xFF222222); RenderUtil.rect(ctx, x() + 36, y() + 20, (int) (76 * pct), 6, hp > max * 0.5f ? 0xFF55FF55 : 0xFFFF5555);
        HudRenderer.text(ctx, this, String.format("%.1f hp", hp), 36, 28, HudRenderer.HUD_TEXT);
    }
}
