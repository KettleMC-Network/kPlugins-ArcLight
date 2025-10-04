package net.kettlemc.kloader;

import net.kettlemc.kloader.loading.Loadable;

public class PluginLoader extends org.bukkit.plugin.java.JavaPlugin {

    private Loadable plugin;

    @Override
    public void onLoad() {
        this.plugin = new KLoader(this);
        plugin.onLoad();
    }

    @Override
    public void onEnable() {
        if (plugin == null) {
            this.plugin = new KLoader(this);
            try { plugin.onLoad(); } catch (Throwable ignored) {}
        }
        plugin.onEnable();
    }

    @Override
    public void onDisable() {
        if (plugin != null) plugin.onDisable();
    }
}
