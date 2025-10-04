package org.bukkit.command;

import org.bukkit.Server;

import java.util.logging.Logger;

/**
 * Simple {@link ConsoleCommandSender} implementation for the stub server.
 */
public class SimpleConsoleCommandSender implements ConsoleCommandSender {

    private final Server server;
    private final Logger logger;

    public SimpleConsoleCommandSender(Server server, Logger logger) {
        this.server = server;
        this.logger = logger;
    }

    @Override
    public void sendMessage(String message) {
        if (message == null || message.isEmpty()) {
            return;
        }
        logger.info(message);
    }

    @Override
    public Server getServer() {
        return server;
    }
}
