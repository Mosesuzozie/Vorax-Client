package com.vorax.mixin;
import com.vorax.data.CombatStats; import net.minecraft.client.MinecraftClient; import net.minecraft.client.network.ClientPlayNetworkHandler; import net.minecraft.entity.EntityStatuses; import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket; import org.spongepowered.asm.mixin.Mixin; import org.spongepowered.asm.mixin.injection.At; import org.spongepowered.asm.mixin.injection.Inject; import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(ClientPlayNetworkHandler.class)
public class NetworkHandlerMixin {
    @Inject(method = "onEntityStatus", at = @At("TAIL"))
    private void vorax$onEntityStatus(EntityStatusS2CPacket packet, CallbackInfo ci) {
        MinecraftClient mc = MinecraftClient.getInstance(); if (mc.player == null || mc.world == null) return;
        if (packet.getStatus() == EntityStatuses.USE_TOTEM_OF_UNDYING && packet.getEntity(mc.world) == mc.player) CombatStats.totemPops++;
    }
}
