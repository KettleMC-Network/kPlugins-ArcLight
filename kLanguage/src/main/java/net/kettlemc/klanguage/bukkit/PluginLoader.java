package net.kettlemc.klanguage.bukkit;

import org.bukkit.plugin.java.JavaPlugin;

public final class PluginLoader extends JavaPlugin {

    private static PluginLoader instance;

    public static PluginLoader getInstance() { return instance; }

    @Override
    public void onLoad() {
        instance = this;
        getLogger().info("[kLanguage] onLoad (stub)");
    }

    @Override
    public void onEnable() {
        // IMPORTANT: no references to Hibernate or KLanguageBukkit here.
        getLogger().info("[kLanguage] enabled (minimal stub; Hibernate disabled).");
    }

    @Override
    public void onDisable() {
        getLogger().info("[kLanguage] disabled.");
    }
}
