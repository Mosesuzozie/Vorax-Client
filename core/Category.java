package com.vorax.core;
public enum Category {
    COMBAT("Combat"), CRYSTAL("Crystal"), MACE("Mace"), MOVEMENT("Movement"), VISUALS("Visuals"), DONUTSMP("DonutSMP"), CLIENT("Client");
    public final String label; Category(String label) { this.label = label; }
}
