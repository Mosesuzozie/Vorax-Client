package com.vorax.module.combat;
import com.vorax.core.*; import net.minecraft.client.MinecraftClient; import net.minecraft.item.Items; import net.minecraft.screen.slot.SlotActionType;
public class AutoTotem extends Module {
    public AutoTotem() { super("AutoTotem", "Offhand totem.", Category.COMBAT); }
    @Override public void onTick() {
        MinecraftClient mc = MinecraftClient.getInstance(); if (mc.player == null || mc.interactionManager == null) return; if (mc.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)) return;
        for (int i = 9; i <= 44; i++) if (mc.player.getInventory().getStack(i).isOf(Items.TOTEM_OF_UNDYING)) { mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, i, 0, SlotActionType.PICKUP, mc.player); mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, 45, 0, SlotActionType.PICKUP, mc.player); if (!mc.player.getOffHandStack().isEmpty()) mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, i, 0, SlotActionType.PICKUP, mc.player); break; }
    }
}
