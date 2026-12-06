package com.vorax.mixin;
import com.vorax.core.ModuleManager; import com.vorax.gui.ClickGuiScreen; import com.vorax.gui.HudEditorScreen; import net.minecraft.client.Keyboard; import net.minecraft.client.MinecraftClient; import org.lwjgl.glfw.GLFW; import org.spongepowered.asm.mixin.Mixin; import org.spongepowered.asm.mixin.injection.At; import org.spongepowered.asm.mixin.injection.Inject; import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(Keyboard.class)
public class KeyboardMixin {
    @Inject(method = "onKey", at = @At("HEAD"))
    private void vorax$onKey(long window, int key, int scancode, int action, int modifiers, CallbackInfo ci) {
        if (action != GLFW.GLFW_PRESS) return; MinecraftClient mc = MinecraftClient.getInstance(); if (mc.currentScreen != null) return;
        if (key == GLFW.GLFW_KEY_RIGHT_SHIFT) { mc.setScreen(new ClickGuiScreen()); return; }
        if (key == GLFW.GLFW_KEY_INSERT) { mc.setScreen(new HudEditorScreen()); return; }
        ModuleManager.onKey(key);
    }
}
