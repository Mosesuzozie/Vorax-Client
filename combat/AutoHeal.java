package com.vorax.module.combat;
import com.vorax.core.*; import com.vorax.setting.DoubleSetting; import net.minecraft.client.MinecraftClient; import net.minecraft.item.SplashPotionItem; import net.minecraft.util.Hand;
public class AutoHeal extends Module {
    private final DoubleSetting health = add(new DoubleSetting("Health", 10.0, 1.0, 20.0, 1.0));
    public AutoHeal() { super("AutoHeal", "Splashes potion.", Category.COMBAT); }
    @Override public void onTick() {
        MinecraftClient mc = MinecraftClient.getInstance(); if (mc.player == null) return;
        if (mc.player.getHealth() <= health.get()) { for (int i = 0; i < 9; i++) if (mc.player.getInventory().getStack(i).getItem() instanceof SplashPotionItem) { mc.player.getInventory().selectedSlot = i; mc.player.setPitch(85f); mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND); mc.player.swingHand(Hand.MAIN_HAND); break; } }
    }
}
