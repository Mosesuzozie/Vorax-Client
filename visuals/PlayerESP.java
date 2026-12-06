package com.vorax.module.visuals;
import com.vorax.core.*; import com.vorax.setting.ColorSetting; import com.vorax.setting.DoubleSetting; import net.minecraft.client.MinecraftClient; import net.minecraft.entity.player.PlayerEntity; import net.minecraft.util.math.Box;
public class PlayerESP extends Module {
    public final ColorSetting color = add(new ColorSetting("Color", 0xFFC8102E)); public final DoubleSetting range = add(new DoubleSetting("Range", 32.0, 8.0, 128.0, 1.0));
    public PlayerESP() { super("Player ESP", "Boxes.", Category.VISUALS); }
    public Box getBox(PlayerEntity player) { if (MinecraftClient.getInstance().player == player || MinecraftClient.getInstance().player.distanceTo(player) > range.get()) return null; return player.getBoundingBox(); }
}
