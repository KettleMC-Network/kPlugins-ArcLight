package org.bukkit.plugin.java;

import org.bukkit.Bukkit;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginDescriptionFile;
import org.bukkit.plugin.PluginLoader;

import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

public class JavaPlugin implements Plugin {
    private final Logger logger = Logger.getLogger(getClass().getName());
    private final Map<String, PluginCommand> commands = new HashMap<>();
    private final SimpleConfig config = new SimpleConfig();

    public void onLoad() {}

    public void onEnable() {}

    public void onDisable() {}

    @Override
    public Logger getLogger() {
        return logger;
    }

    public SimpleConfig getConfig() {
        return config;
    }

    public PluginCommand getCommand(String name) {
        return commands.computeIfAbsent(name, PluginCommand::new);
    }

    public void registerCommand(String name) {
        PluginCommand command = commands.computeIfAbsent(name, PluginCommand::new);
        Bukkit.registerPluginCommand(name, command);
    }

    @Override
    public PluginDescriptionFile getDescription() {
        return new PluginDescriptionFile(getName(), "1.0.0", getClass().getName());
    }

    @Override
    public PluginLoader getPluginLoader() {
        return new PluginLoader();
    }

    public static class SimpleConfig {
        public String getString(String path, String def) {
            return def;
        }
    }
}
