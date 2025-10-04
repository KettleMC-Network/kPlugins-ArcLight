package org.bukkit.scheduler;

import org.bukkit.plugin.Plugin;

public interface BukkitScheduler {

    default BukkitTask runTaskLater(Plugin plugin, Runnable runnable, long delay) {
        runnable.run();
        return () -> {};
    }

    default BukkitTask runTaskTimerAsynchronously(Plugin plugin, Runnable runnable, long delay, long period) {
        runnable.run();
        return () -> {};
    }

    default BukkitTask runTaskTimer(Plugin plugin, Runnable runnable, long delay, long period) {
        runnable.run();
        return () -> {};
    }
}
