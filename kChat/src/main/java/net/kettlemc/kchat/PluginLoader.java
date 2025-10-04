package net.kettlemc.kchat;

import net.kettlemc.kchat.loading.Loadable;

public class PluginLoader extends org.bukkit.plugin.java.JavaPlugin {

    private Loadable plugin;

    @Override
    public void onLoad() {
        // Do not create KChat yet (SLAMS/Minimessage classes may not be present)
    }

    @Override
    public void onEnable() {
        if (plugin == null) {
            this.plugin = new KChat(this);
            try { plugin.onLoad(); } catch (Throwable ignored) {}
        }
        plugin.onEnable();
    }

    @Override
    public void onDisable() {
        if (plugin != null) plugin.onDisable();
    }
}
