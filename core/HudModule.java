package com.vorax.core;
import com.vorax.setting.BooleanSetting; import com.vorax.setting.ColorSetting; import com.vorax.setting.DoubleSetting; import net.minecraft.client.gui.DrawContext;
public abstract class HudModule extends Module {
    public final DoubleSetting posX = add(new DoubleSetting("X", 10, 0, 4000, 1)); public final DoubleSetting posY = add(new DoubleSetting("Y", 10, 0, 4000, 1));
    public final DoubleSetting scale = add(new DoubleSetting("Scale", 1.0, 0.5, 3.0, 0.05)); public final ColorSetting color = add(new ColorSetting("Color", 0xFFFFFFFF));
    public final BooleanSetting background = add(new BooleanSetting("Background", true));
    protected HudModule(String name, String description, Category category) { super(name, description, category); }
    public abstract int getWidth(); public abstract int getHeight(); public abstract void render(DrawContext ctx);
    public int x() { return (int) (double) posX.get(); } public int y() { return (int) (double) posY.get(); }
}
