package org.bukkit.scheduler;

import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;

public abstract class BukkitRunnable implements Runnable {
    public abstract void run();

    public BukkitTask runTaskLater(Plugin plugin, long delay) {
        return Bukkit.getScheduler().runTaskLater(plugin, this, delay);
    }

    public BukkitTask runTaskTimerAsynchronously(Plugin plugin, long delay, long period) {
        return Bukkit.getScheduler().runTaskTimerAsynchronously(plugin, this, delay, period);
    }

    public BukkitTask runTaskTimer(Plugin plugin, long delay, long period) {
        return Bukkit.getScheduler().runTaskTimer(plugin, this, delay, period);
    }

    public BukkitTask runTask(Plugin plugin) {
        return Bukkit.getScheduler().runTaskLater(plugin, this, 0L);
    }

    public void cancel() {
        // no-op
    }
}
