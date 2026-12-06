package com.vorax.setting;
import com.google.gson.JsonElement; import java.util.function.BooleanSupplier;
public abstract class Setting<T> {
    private final String name; protected T value; private final T defaultValue; private BooleanSupplier visible = () -> true;
    protected Setting(String name, T defaultValue) { this.name = name; this.defaultValue = defaultValue; this.value = defaultValue; }
    public Setting<T> visibleWhen(BooleanSupplier s) { this.visible = s; return this; } public String getName() { return name; }
    public T get() { return value; } public void set(T v) { this.value = v; } public void reset() { this.value = defaultValue; }
    public boolean isVisible() { return visible.getAsBoolean(); } public abstract JsonElement toJson(); public abstract void fromJson(JsonElement json);
}
