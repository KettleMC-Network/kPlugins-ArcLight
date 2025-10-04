package net.kettlemc.klanguage.bukkit;

import net.kettlemc.klanguage.bukkit.loading.Loadable;
import org.bukkit.plugin.java.JavaPlugin;

public class PluginLoader extends JavaPlugin {

    private Loadable plugin;

    @Override
    public void onLoad() {
        // Do not touch external libs yet; kLoader will load them.
    }

    @Override
    public void onEnable() {
        if (plugin == null) {
            this.plugin = new KLanguageBukkit(this);
            try { plugin.onLoad(); } catch (Throwable ignored) {}
        }
        plugin.onEnable();
    }

    @Override
    public void onDisable() {
        if (plugin != null) plugin.onDisable();
    }
}
