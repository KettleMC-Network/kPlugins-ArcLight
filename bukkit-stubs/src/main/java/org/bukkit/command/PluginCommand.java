package org.bukkit.command;

import java.util.ArrayList;
import java.util.List;

public class PluginCommand extends Command {
    private CommandExecutor executor;
    private TabCompleter tabCompleter;

    public PluginCommand(String name) {
        super(name);
    }

    public void setExecutor(CommandExecutor executor) {
        this.executor = executor;
    }

    public CommandExecutor getExecutor() {
        return executor;
    }

    public void setTabCompleter(TabCompleter tabCompleter) {
        this.tabCompleter = tabCompleter;
    }

    public TabCompleter getTabCompleter() {
        return tabCompleter;
    }

    public boolean execute(CommandSender sender, String label, String[] args) {
        return executor != null && executor.onCommand(sender, this, label, args);
    }

    public List<String> tabComplete(CommandSender sender, String alias, String[] args) {
        if (tabCompleter == null) {
            return new ArrayList<>();
        }
        List<String> result = tabCompleter.onTabComplete(sender, this, alias, args);
        return result != null ? result : new ArrayList<>();
    }
}
