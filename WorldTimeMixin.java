package com.vorax.mixin;
import com.vorax.data.ServerStats; import net.minecraft.client.network.ClientPlayNetworkHandler; import net.minecraft.network.packet.s2c.play.WorldTimeUpdateS2CPacket; import org.spongepowered.asm.mixin.Mixin; import org.spongepowered.asm.mixin.injection.At; import org.spongepowered.asm.mixin.injection.Inject; import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(ClientPlayNetworkHandler.class)
public class WorldTimeMixin {
    @Inject(method = "onWorldTimeUpdate", at = @At("TAIL"))
    private void vorax$onWorldTimeUpdate(WorldTimeUpdateS2CPacket packet, CallbackInfo ci) { ServerStats.updateWorldTime(packet.getTime()); }
}
