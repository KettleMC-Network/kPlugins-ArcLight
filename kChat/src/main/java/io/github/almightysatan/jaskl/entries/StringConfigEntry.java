package io.github.almightysatan.jaskl.entries;

import io.github.almightysatan.jaskl.Config;

public class StringConfigEntry {
    private final String value;
    private StringConfigEntry(String value) { this.value = value; }
    public static StringConfigEntry of(Config config, String key, String description, String defaultValue) {
        return new StringConfigEntry(defaultValue);
    }
    public String getValue() { return value; }
}
