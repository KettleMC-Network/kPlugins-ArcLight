package org.bukkit.plugin;

import org.bukkit.event.Listener;

public interface PluginManager {

    void registerEvents(Listener listener, Plugin plugin);

    Plugin getPlugin(String name);

    /**
     * Tiny in-memory implementation used by the stubs. Keeps behaviour identical
     * to the previous concrete class while matching the Bukkit API shape.
     */
    final class Simple implements PluginManager {
        @Override
        public void registerEvents(Listener listener, Plugin plugin) {
            // no-op
        }

        @Override
        public Plugin getPlugin(String name) {
            return null;
        }
    }
}
