package com.vorax.mixin;
import com.vorax.core.ModuleManager; import com.vorax.module.donutsmp.ChatFilter; import net.minecraft.client.gui.hud.ChatHud; import net.minecraft.client.gui.hud.MessageIndicator; import net.minecraft.network.message.MessageSignatureData; import net.minecraft.text.Text; import org.spongepowered.asm.mixin.Mixin; import org.spongepowered.asm.mixin.injection.At; import org.spongepowered.asm.mixin.injection.Inject; import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(ChatHud.class)
public class ChatHudMixin {
    @Inject(method = "addMessage(Lnet/minecraft/text/Text;Lnet/minecraft/network/message/MessageSignatureData;Lnet/minecraft/client/gui/hud/MessageIndicator;)V", at = @At("HEAD"), cancellable = true)
    private void vorax$onChatMessage(Text message, MessageSignatureData signature, MessageIndicator indicator, CallbackInfo ci) {
        ChatFilter filter = (ChatFilter) ModuleManager.get("Chat Filter");
        if (filter != null && filter.isEnabled()) {
            String text = message.getString(); if (filter.hideAuctions.get() && text.contains("[Auction]")) { ci.cancel(); return; } if (filter.hideJoins.get() && (text.contains("joined the game") || text.contains("left the game"))) { ci.cancel(); }
        }
    }
}
