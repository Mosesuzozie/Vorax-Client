package com.vorax.module.client;
import com.vorax.core.*; import com.vorax.gui.ClickGuiScreen; import net.minecraft.client.MinecraftClient;
public class ClickGuiModule extends Module {
    public ClickGuiModule() { super("Click GUI", "Opens the VØRAX interface.", Category.CLIENT); } @Override protected void onEnable() { MinecraftClient.getInstance().setScreen(new ClickGuiScreen()); setEnabled(false); }
}
