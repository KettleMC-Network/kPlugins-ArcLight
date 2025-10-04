package org.bukkit;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public enum Material {
    AIR(0),
    STONE(131),
    DIAMOND_SWORD(1561),
    IRON_PICKAXE(250),
    GOLDEN_APPLE(0);

    private static final Map<String, Material> BY_NAME = new HashMap<>();

    static {
        for (Material material : values()) {
            BY_NAME.put(material.name(), material);
        }
    }

    private final int maxDurability;

    Material(int maxDurability) {
        this.maxDurability = maxDurability;
    }

    public short getMaxDurability() {
        return (short) maxDurability;
    }

    public static Material getMaterial(String name) {
        if (name == null) {
            return null;
        }
        return BY_NAME.get(name.toUpperCase(Locale.ROOT));
    }
}
