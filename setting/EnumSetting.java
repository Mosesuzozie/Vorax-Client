package com.vorax.setting;
import com.google.gson.JsonElement; import com.google.gson.JsonPrimitive;
public class EnumSetting<E extends Enum<E>> extends Setting<E> {
    private final E[] values;
    @SuppressWarnings("unchecked") public EnumSetting(String n, E d) { super(n, d); this.values = (E[]) d.getDeclaringClass().getEnumConstants(); }
    public void cycle(int dir) { value = values[(value.ordinal() + dir + values.length) % values.length]; }
    @Override public JsonElement toJson() { return new JsonPrimitive(value.name()); }
    @Override public void fromJson(JsonElement j) { try { value = Enum.valueOf(value.getDeclaringClass(), j.getAsString()); } catch (Exception ignored) {} }
}
