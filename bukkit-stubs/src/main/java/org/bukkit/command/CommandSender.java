package org.bukkit.command;

import org.bukkit.Server;

public interface CommandSender {
    default void sendMessage(String message) {
        // no-op
    }

    default boolean hasPermission(String permission) {
        return true;
    }

    default boolean isOp() {
        return true;
    }

    default void setOp(boolean value) {
        // no-op
    }

    default String getName() {
        return "CONSOLE";
    }

    default Server getServer() {
        return org.bukkit.Bukkit.getServer();
    }
}
