package com.vorax.mixin;
import com.vorax.core.ModuleManager; import com.vorax.module.movement.InventoryMove; import net.minecraft.client.MinecraftClient; import net.minecraft.client.input.Input; import net.minecraft.client.input.KeyboardInput; import net.minecraft.client.gui.screen.ingame.InventoryScreen; import org.spongepowered.asm.mixin.Mixin; import org.spongepowered.asm.mixin.injection.At; import org.spongepowered.asm.mixin.injection.Inject; import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(KeyboardInput.class)
public class KeyboardInputMixin {
    @Inject(method = "tick", at = @At("TAIL"))
    private void vorax$tick(boolean slowDown, float slowDownFactor, CallbackInfo ci) {
        InventoryMove module = (InventoryMove) ModuleManager.get("Inventory Move");
        if (module != null && module.isEnabled()) {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.currentScreen instanceof InventoryScreen) {
                Input input = (Input) (Object) this; input.pressingForward = mc.options.forwardKey.isPressed(); input.pressingBack = mc.options.backKey.isPressed(); input.pressingLeft = mc.options.leftKey.isPressed(); input.pressingRight = mc.options.rightKey.isPressed(); input.movementForward = input.pressingForward ? 1.0f : (input.pressingBack ? -1.0f : 0.0f); input.movementSideways = input.pressingLeft ? 1.0f : (input.pressingRight ? -1.0f : 0.0f);
            }
        }
    }
}
