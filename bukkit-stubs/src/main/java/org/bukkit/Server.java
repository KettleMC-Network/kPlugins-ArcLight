package org.bukkit;

import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.plugin.PluginManager;
import org.bukkit.scheduler.BukkitScheduler;

import java.util.logging.Logger;

/**
 * Minimal server facade used only for compilation of KettleMC plugins.
 */
public interface Server {
    Logger getLogger();

    PluginManager getPluginManager();

    BukkitScheduler getScheduler();

    int broadcastMessage(String message);

    ConsoleCommandSender getConsoleSender();

    boolean dispatchCommand(CommandSender sender, String commandLine);

    void shutdown();
}
