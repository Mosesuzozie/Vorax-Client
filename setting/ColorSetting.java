package com.vorax.setting;
import com.google.gson.JsonElement; import com.google.gson.JsonPrimitive;
public class ColorSetting extends Setting<Integer> {
    public ColorSetting(String n, int argb) { super(n, argb); } public int argb() { return value; }
    @Override public JsonElement toJson() { return new JsonPrimitive(value); } @Override public void fromJson(JsonElement j) { value = j.getAsInt(); }
}
