package org.bukkit.metadata;

import org.bukkit.plugin.Plugin;

public class FixedMetadataValue implements MetadataValue {
    private final Plugin plugin;
    private final Object value;

    public FixedMetadataValue(Plugin plugin, Object value) {
        this.plugin = plugin;
        this.value = value;
    }

    public Plugin getOwningPlugin() {
        return plugin;
    }

    @Override
    public Object value() {
        return value;
    }
}
