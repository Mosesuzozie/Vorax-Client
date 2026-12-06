package com.vorax.setting;
import com.google.gson.JsonElement; import com.google.gson.JsonPrimitive;
public class DoubleSetting extends Setting<Double> {
    private final double min, max, step;
    public DoubleSetting(String n, double d, double min, double max, double step) { super(n, d); this.min = min; this.max = max; this.step = step; }
    @Override public void set(Double v) { value = Math.max(min, Math.min(max, Math.round(v / step) * step)); }
    public double min() { return min; } public double max() { return max; } public double percent() { return (value - min) / (max - min); }
    @Override public JsonElement toJson() { return new JsonPrimitive(value); } @Override public void fromJson(JsonElement j) { set(j.getAsDouble()); }
}
