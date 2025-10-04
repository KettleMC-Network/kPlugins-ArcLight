package net.kettlemc.kchat.config;

public class Configuration {

    public static final StringEntry CHAT_FORMAT = new StringEntry("%rank_display_name% &8| &7%player% &8» &7%message%");
    public static final StringEntry DEFAULT_PREFIX = new StringEntry("&7");
    public static final StringEntry DEFAULT_SUFFIX = new StringEntry("&7");

    public static boolean load() { return true; }
    public static void unload() { /* no-op */ }
    public static boolean write() { return true; }

    public static final class StringEntry {
        private final String def;
        private String value;
        public StringEntry(String def) { this.def = def; this.value = def; }
        public String getDefaultValue() { return def; }
        public String getValue() { return value; }
        public void setValue(String v) { this.value = v; }
    }
    public static final class BooleanEntry {
        private final boolean def;
        private boolean value;
        public BooleanEntry(boolean def) { this.def = def; this.value = def; }
        public boolean getDefaultValue() { return def; }
        public boolean getValue() { return value; }
        public void setValue(boolean v) { this.value = v; }
    }
}
