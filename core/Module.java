package com.vorax.core;
import com.vorax.keybind.Keybind; import com.vorax.setting.Setting; import java.util.ArrayList; import java.util.List;
public abstract class Module {
    private final String name, description; private final Category category; private final Keybind keybind = new Keybind();
    private final List<Setting<?>> settings = new ArrayList<>(); private boolean enabled;
    protected Module(String name, String description, Category category) { this.name = name; this.description = description; this.category = category; }
    protected <T extends Setting<?>> T add(T setting) { settings.add(setting); return setting; }
    public final void toggle() { setEnabled(!enabled); }
    public final void setEnabled(boolean value) {
        if (this.enabled == value) return; this.enabled = value;
        if (value) onEnable(); else onDisable();
    }
    protected void onEnable() {} protected void onDisable() {} public void onTick() {}
    public boolean onKey(int key) { if (keybind.matchesKey(key)) { toggle(); return true; } return false; }
    public boolean onMouse(int button) { if (keybind.matchesMouse(button)) { toggle(); return true; } return false; }
    public String getName() { return name; } public String getDescription() { return description; } public Category getCategory() { return category; }
    public Keybind getKeybind() { return keybind; } public List<Setting<?>> getSettings() { return settings; } public boolean isEnabled() { return enabled; }
}
