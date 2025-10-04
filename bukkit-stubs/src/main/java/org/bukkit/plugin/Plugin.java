package org.bukkit.plugin;

import org.bukkit.Server;
import org.bukkit.command.PluginCommand;

import java.io.File;
import java.util.logging.Logger;

public interface Plugin {
    default Logger getLogger() {
        return Logger.getLogger(getClass().getName());
    }

    default String getName() {
        return getClass().getSimpleName();
    }

    default Server getServer() {
        return org.bukkit.Bukkit.getServer();
    }

    default PluginDescriptionFile getDescription() {
        return new PluginDescriptionFile(getName(), "1.0.0", getClass().getName());
    }

    default PluginLoader getPluginLoader() {
        return new PluginLoader();
    }

    default File getDataFolder() {
        return new File(".");
    }

    default void saveDefaultConfig() {
    }

    default PluginCommand getCommand(String name) {
        return org.bukkit.Bukkit.getPluginCommand(name);
    }
}
