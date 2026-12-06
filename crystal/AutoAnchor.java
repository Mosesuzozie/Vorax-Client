package com.vorax.module.crystal;
import com.vorax.core.*; import net.minecraft.client.MinecraftClient; import net.minecraft.item.Items; import net.minecraft.util.Hand; import net.minecraft.util.hit.BlockHitResult; import net.minecraft.util.math.BlockPos; import net.minecraft.util.math.Direction; import net.minecraft.util.math.Vec3d;
public class AutoAnchor extends Module {
    public AutoAnchor() { super("AutoAnchor", "Places anchor.", Category.CRYSTAL); }
    @Override public void onTick() {
        MinecraftClient mc = MinecraftClient.getInstance(); if (mc.player == null || mc.world == null) return; BlockPos targetPos = mc.player.getBlockPos().down(); if (!mc.world.getBlockState(targetPos).isAir()) return;
        for (int i = 0; i < 9; i++) if (mc.player.getInventory().getStack(i).isOf(Items.RESPAWN_ANCHOR)) { mc.player.getInventory().selectedSlot = i; mc.interactionManager.interactBlock(mc.player, Hand.MAIN_HAND, new BlockHitResult(Vec3d.ofCenter(targetPos), Direction.UP, targetPos, false)); mc.player.swingHand(Hand.MAIN_HAND); return; }
    }
}
