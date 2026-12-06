package com.vorax.setting;
import com.google.gson.JsonElement; import com.google.gson.JsonPrimitive;
public class BooleanSetting extends Setting<Boolean> {
    public BooleanSetting(String n, boolean d) { super(n, d); } public void toggle() { value = !value; }
    @Override public JsonElement toJson() { return new JsonPrimitive(value); } @Override public void fromJson(JsonElement j) { value = j.getAsBoolean(); }
}
