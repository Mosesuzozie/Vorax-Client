package com.vorax.module.crystal;
import com.vorax.core.*; import net.minecraft.client.MinecraftClient; import net.minecraft.entity.decoration.EndCrystalEntity; import net.minecraft.item.Items; import net.minecraft.util.Hand; import net.minecraft.util.hit.BlockHitResult; import net.minecraft.util.math.BlockPos; import net.minecraft.util.math.Direction; import net.minecraft.util.math.Vec3d; import net.minecraft.block.Blocks;
public class AutoCrystal extends Module {
    public AutoCrystal() { super("AutoCrystal", "Places/Breaks.", Category.CRYSTAL); }
    @Override public void onTick() {
        MinecraftClient mc = MinecraftClient.getInstance(); if (mc.player == null || mc.world == null) return;
        for (EndCrystalEntity c : mc.world.getEntitiesByClass(EndCrystalEntity.class, mc.player.getBoundingBox().expand(4.5), e -> true)) if (mc.player.distanceTo(c) <= 4.5) { mc.interactionManager.attackEntity(mc.player, c); mc.player.swingHand(Hand.MAIN_HAND); return; }
        BlockPos targetPos = null;
        for (BlockPos pos : BlockPos.iterate(mc.player.getBlockPos().add(-4, -3, -4), mc.player.getBlockPos().add(4, 3, 4))) if ((mc.world.getBlockState(pos).isOf(Blocks.OBSIDIAN) || mc.world.getBlockState(pos).isOf(Blocks.BEDROCK)) && mc.world.getBlockState(pos.up()).isAir() && mc.player.getEyePos().distanceTo(Vec3d.ofCenter(pos)) <= 4.5) { targetPos = pos.up(); break; }
        if (targetPos != null) for (int i = 0; i < 9; i++) if (mc.player.getInventory().getStack(i).isOf(Items.END_CRYSTAL)) { mc.player.getInventory().selectedSlot = i; mc.interactionManager.interactBlock(mc.player, Hand.MAIN_HAND, new BlockHitResult(Vec3d.ofCenter(targetPos.down()), Direction.UP, targetPos.down(), false)); mc.player.swingHand(Hand.MAIN_HAND); return; }
    }
}
