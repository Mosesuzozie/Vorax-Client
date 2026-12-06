package com.vorax.module.combat;
import com.vorax.core.*; import com.vorax.util.HudRenderer; import com.vorax.setting.BooleanSetting; import net.minecraft.client.MinecraftClient; import net.minecraft.client.gui.DrawContext; import net.minecraft.entity.player.PlayerInventory; import net.minecraft.item.Item; import net.minecraft.item.ItemStack;
public class ItemCountModule extends HudModule {
    private final Item item; private final BooleanSetting label = add(new BooleanSetting("Show Label", true));
    public ItemCountModule(String name, String desc, Category cat, Item item) { super(name, desc, cat); this.item = item; }
    private int count() { var mc = MinecraftClient.getInstance(); if (mc.player == null) return 0; PlayerInventory inv = mc.player.getInventory(); int n = 0; for (ItemStack s : inv.main) if (s.isOf(item)) n += s.getCount(); for (ItemStack s : inv.offHand) if (s.isOf(item)) n += s.getCount(); return n; }
    @Override public int getWidth() { return 60; } @Override public int getHeight() { return 10; }
    @Override public void render(DrawContext ctx) { HudRenderer.line(ctx, this, (label.get() ? item.getName().getString() + ": " : "") + count()); }
}
