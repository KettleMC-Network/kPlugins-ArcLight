package io.github.almightysatan.jaskl.entries;

import io.github.almightysatan.jaskl.Config;

public class BooleanConfigEntry {
    private final boolean value;
    private BooleanConfigEntry(boolean value) { this.value = value; }
    public static BooleanConfigEntry of(Config config, String key, String description, boolean defaultValue) {
        return new BooleanConfigEntry(defaultValue);
    }
    public boolean getValue() { return value; }
}
