package com.vorax.core;
import com.vorax.module.client.*; import com.vorax.module.combat.*; import com.vorax.module.crystal.*; import com.vorax.module.donutsmp.*; import com.vorax.module.mace.*; import com.vorax.module.movement.*; import com.vorax.module.visuals.*;
import java.util.*;
public final class ModuleManager {
    private static final List<Module> ALL = new ArrayList<>(); private static final Map<String, Module> BY_NAME = new HashMap<>();
    public static void init() {
        reg(new InfoHud()); reg(new CpsDisplay()); reg(new MemoryDisplay()); reg(new SessionTimer()); reg(new ClickGuiModule());
        reg(new AimAssist()); reg(new AutoHeal()); reg(new AutoTotem()); reg(new ShieldStatus()); reg(new LowHealthWarning()); reg(new TotemPopCounter());
        reg(new ItemCountModule("Totem Counter", "Totems", Category.COMBAT, net.minecraft.item.Items.TOTEM_OF_UNDYING));
        reg(new ItemCountModule("Crystal Counter", "Crystals", Category.CRYSTAL, net.minecraft.item.Items.END_CRYSTAL));
        reg(new ItemCountModule("Pearl Counter", "Pearls", Category.COMBAT, net.minecraft.item.Items.ENDER_PEARL));
        reg(new TargetHud()); reg(new MaceDamageCalculator()); reg(new MaceFallDistance());
        reg(new AutoCrystal()); reg(new AutoAnchor()); reg(new PlayerESP()); reg(new CustomCrosshair()); reg(new CustomHitmarker());
        reg(new ServerInfoHud()); reg(new ChatFilter()); reg(new PriceCalculator());
        reg(new Sprint()); reg(new InventoryMove()); reg(new VelocityHud()); reg(new DirectionHud()); reg(new CoordinatesHud()); reg(new SpeedDisplay());
    }
    private static void reg(Module m) { ALL.add(m); BY_NAME.put(m.getName().toLowerCase(Locale.ROOT), m); }
    public static List<Module> all() { return Collections.unmodifiableList(ALL); }
    public static Module get(String name) { return BY_NAME.get(name.toLowerCase(Locale.ROOT)); }
    public static List<Module> byCategory(Category c) { return ALL.stream().filter(m -> m.getCategory() == c).toList(); }
    public static List<Module> search(String q) { String s = q.trim().toLowerCase(Locale.ROOT); return ALL.stream().filter(m -> m.getName().toLowerCase(Locale.ROOT).contains(s) || m.getCategory().label.toLowerCase(Locale.ROOT).contains(s)).toList(); }
    public static void onTick() { for (Module m : ALL) if (m.isEnabled()) m.onTick(); }
    public static void onKey(int key) { for (Module m : ALL) if (m.onKey(key)) return; }
    public static void onMouse(int button) { for (Module m : ALL) if (m.onMouse(button)) return; }
}
