package org.bukkit;

import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.command.SimpleConsoleCommandSender;
import org.bukkit.plugin.PluginManager;
import org.bukkit.scheduler.BukkitScheduler;

import java.util.logging.Logger;

/**
 * Lightweight in-memory implementation of {@link Server} for stubs.
 */
public final class SimpleServer implements Server {
    private final Logger logger = Logger.getLogger("Bukkit");
    private final PluginManager pluginManager = new PluginManager.Simple();
    private final BukkitScheduler scheduler = new BukkitScheduler() {
    };
    private final ConsoleCommandSender consoleSender = new SimpleConsoleCommandSender(this, logger);

    @Override
    public Logger getLogger() {
        return logger;
    }

    @Override
    public PluginManager getPluginManager() {
        return pluginManager;
    }

    @Override
    public BukkitScheduler getScheduler() {
        return scheduler;
    }

    @Override
    public int broadcastMessage(String message) {
        logger.info(message);
        return 0;
    }

    @Override
    public ConsoleCommandSender getConsoleSender() {
        return consoleSender;
    }

    @Override
    public boolean dispatchCommand(CommandSender sender, String commandLine) {
        logger.info("Dispatching command: " + commandLine);
        return true;
    }

    @Override
    public void shutdown() {
        logger.info("Server shutting down (stub).");
    }
}
