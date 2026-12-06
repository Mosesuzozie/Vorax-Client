package com.vorax.keybind;
import net.minecraft.client.util.InputUtil; import org.lwjgl.glfw.GLFW;
public class Keybind {
    private int code = GLFW.GLFW_KEY_UNKNOWN; private boolean mouse;
    public boolean isBound() { return code != GLFW.GLFW_KEY_UNKNOWN; }
    public void setKey(int c) { code = c; mouse = false; } public void setMouse(int b) { code = b; mouse = true; }
    public void clear() { code = GLFW.GLFW_KEY_UNKNOWN; mouse = false; }
    public boolean matchesKey(int k) { return !mouse && isBound() && code == k; } public boolean matchesMouse(int b) { return mouse && code == b; }
    public String display() { if (!isBound()) return "NONE"; if (mouse) return "MOUSE " + (code + 1); return InputUtil.Type.KEYSYM.createFromCode(code).getLocalizedText().getString().toUpperCase(); }
    public String serialize() { return (mouse ? "m:" : "k:") + code; }
    public static Keybind deserialize(String s) {
        Keybind k = new Keybind(); if (s == null || s.length() < 3) return k;
        int v = Integer.parseInt(s.substring(2)); if (s.startsWith("m:")) k.setMouse(v); else if (v != GLFW.GLFW_KEY_UNKNOWN) k.setKey(v); return k;
    }
}
