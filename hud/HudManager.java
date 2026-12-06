package com.vorax.hud;
import com.vorax.core.HudModule; import com.vorax.core.Module; import com.vorax.core.ModuleManager; import net.minecraft.client.gui.DrawContext; import net.minecraft.client.render.RenderTickCounter;
public final class HudManager {
    public static void render(DrawContext ctx, RenderTickCounter tick) { for (Module m : ModuleManager.all()) if (m instanceof HudModule h && h.isEnabled()) { try { h.render(ctx); } catch (Exception ignored) {} } }
}
