package com.vorax.mixin;
import com.vorax.module.visuals.CustomHitmarker; import com.vorax.core.ModuleManager; import net.minecraft.client.network.ClientPlayerInteractionManager; import net.minecraft.entity.Entity; import net.minecraft.entity.player.PlayerEntity; import org.spongepowered.asm.mixin.Mixin; import org.spongepowered.asm.mixin.injection.At; import org.spongepowered.asm.mixin.injection.Inject; import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(ClientPlayerInteractionManager.class)
public class ClientPlayerInteractionManagerMixin {
    @Inject(method = "attackEntity", at = @At("TAIL"))
    private void vorax$onAttackEntity(PlayerEntity player, Entity target, CallbackInfo ci) {
        CustomHitmarker hitmarker = (CustomHitmarker) ModuleManager.get("Custom Hitmarker"); if (hitmarker != null && hitmarker.isEnabled()) hitmarker.onHit();
    }
}
