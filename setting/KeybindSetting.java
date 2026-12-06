package com.vorax.setting;
import com.google.gson.JsonElement; import com.google.gson.JsonPrimitive; import com.vorax.keybind.Keybind;
public class KeybindSetting extends Setting<Keybind> {
    public KeybindSetting(String n) { super(n, new Keybind()); }
    @Override public JsonElement toJson() { return new JsonPrimitive(value.serialize()); } @Override public void fromJson(JsonElement j) { value = Keybind.deserialize(j.getAsString()); }
}
