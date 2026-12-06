package com.vorax.event;
import com.vorax.core.ModuleManager; import com.vorax.hud.HudManager; import com.vorax.module.visuals.CustomHitmarker; import com.vorax.module.visuals.PlayerESP;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents; import net.fabricmc.fabric.api.client.rendering.v1.HudElementRegistry; import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.MinecraftClient; import net.minecraft.client.render.*; import net.minecraft.client.util.math.MatrixStack; import net.minecraft.entity.player.PlayerEntity; import net.minecraft.util.Identifier; import net.minecraft.util.math.Box; import net.minecraft.util.math.Vec3d;
public final class Events {
    public static void init() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> ModuleManager.onTick());
        HudElementRegistry.addLast(Identifier.of("vorax", "hud"), (ctx, tick) -> {
            com.vorax.module.combat.LowHealthWarning lhw = (com.vorax.module.combat.LowHealthWarning) ModuleManager.get("Low Health"); if (lhw != null) lhw.renderOverlay(ctx);
            HudManager.render(ctx, tick); CustomHitmarker hm = (CustomHitmarker) ModuleManager.get("Custom Hitmarker"); if (hm != null) hm.render(ctx);
        });
        WorldRenderEvents.AFTER_ENTITIES.register(context -> {
            PlayerESP esp = (PlayerESP) ModuleManager.get("Player ESP"); if (esp == null || !esp.isEnabled()) return;
            MinecraftClient mc = MinecraftClient.getInstance(); if (mc.world == null || mc.player == null) return;
            MatrixStack matrices = context.matrixStack(); Vec3d camPos = context.camera().getPos(); VertexConsumerProvider.Immediate vertexConsumers = mc.getBufferBuilders().getEntityVertexConsumers(); VertexConsumer lines = vertexConsumers.getBuffer(RenderLayer.getLines());
            for (PlayerEntity player : mc.world.getPlayers()) {
                Box box = esp.getBox(player); if (box == null) continue; box = box.offset(-camPos.x, -camPos.y, -camPos.z);
                float r = ((esp.color.argb() >> 16) & 0xFF) / 255f, g = ((esp.color.argb() >> 8) & 0xFF) / 255f, b = (esp.color.argb() & 0xFF) / 255f, a = ((esp.color.argb() >> 24) & 0xFF) / 255f;
                WorldRenderer.drawBox(matrices, lines, box, r, g, b, a);
            } vertexConsumers.draw();
        });
    }
}
