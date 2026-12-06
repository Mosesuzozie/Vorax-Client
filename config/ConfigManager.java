package com.vorax.config;
import com.google.gson.*; import com.vorax.Vorax; import com.vorax.core.Module; import com.vorax.core.ModuleManager; import com.vorax.setting.Setting; import net.fabricmc.loader.api.FabricLoader;
import java.io.IOException; import java.nio.file.*; import java.util.List; import java.util.stream.Stream;

public final class ConfigManager {
    private static final Path DIR = FabricLoader.getInstance().getConfigDir().resolve("vorax");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create(); private static String current = "default";
    public static void init() { try { Files.createDirectories(DIR); } catch (IOException e) {} load(current); Runtime.getRuntime().addShutdownHook(new Thread(ConfigManager::save)); }
    public static String current() { return current; }
    public static void save() {
        JsonObject root = new JsonObject(); JsonObject mods = new JsonObject();
        for (Module m : ModuleManager.all()) {
            JsonObject o = new JsonObject(); o.addProperty("enabled", m.isEnabled()); o.addProperty("keybind", m.getKeybind().serialize());
            JsonObject s = new JsonObject(); for (Setting<?> st : m.getSettings()) s.add(st.getName(), st.toJson());
            o.add("settings", s); mods.add(m.getName(), o);
        } root.add("modules", mods);
        try { Files.writeString(DIR.resolve(current + ".json"), GSON.toJson(root)); } catch (IOException e) {}
    }
    public static void load(String name) {
        Path f = DIR.resolve(name + ".json"); if (!Files.exists(f)) return; current = name;
        try {
            JsonObject root = JsonParser.parseString(Files.readString(f)).getAsJsonObject(); JsonObject mods = root.getAsJsonObject("modules");
            for (Module m : ModuleManager.all()) {
                if (!mods.has(m.getName())) continue; JsonObject o = mods.getAsJsonObject(m.getName());
                m.getKeybind().deserialize(o.get("keybind").getAsString()); JsonObject s = o.getAsJsonObject("settings");
                for (Setting<?> st : m.getSettings()) if (s.has(st.getName())) st.fromJson(s.get(st.getName()));
                m.setEnabled(o.get("enabled").getAsBoolean());
            }
        } catch (Exception e) {}
    }
    public static void delete(String name) { try { Files.deleteIfExists(DIR.resolve(name + ".json")); } catch (IOException ignored) {} }
    public static List<String> list() { try (Stream<Path> s = Files.list(DIR)) { return s.filter(p -> p.toString().endsWith(".json")).map(p -> p.getFileName().toString().replace(".json", "")).toList(); } catch (IOException e) { return List.of(); } }
}
