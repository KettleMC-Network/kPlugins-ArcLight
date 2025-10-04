
package net.kettlemc.kcommon.bukkit;

import org.bukkit.Bukkit;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.PluginCommand;
import org.bukkit.command.TabCompleter;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * Minimal ContentManager stub for 1.18.2 to make kEssentials compile.
 * It only wires simple command executors / tab completers and listeners.
 */
public class ContentManager {

    private final JavaPlugin plugin;

    public ContentManager(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    public void registerCommand(String name, CommandExecutor executor) {
        if (name == null || executor == null) return;
        PluginCommand cmd = plugin.getCommand(name);
        if (cmd != null) {
            cmd.setExecutor(executor);
            if (executor instanceof TabCompleter) {
                cmd.setTabCompleter((TabCompleter) executor);
            }
        } else {
            plugin.getLogger().warning("[kCommon] Command '" + name + "' is not declared in plugin.yml.");
        }
    }

    public void registerListener(Listener listener) {
        if (listener == null) return;
        Bukkit.getPluginManager().registerEvents(listener, plugin);
    }
}
