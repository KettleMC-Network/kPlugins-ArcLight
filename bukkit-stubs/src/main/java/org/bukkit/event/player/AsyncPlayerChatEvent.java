package org.bukkit.event.player;

import org.bukkit.entity.Player;

import java.util.Collections;
import java.util.Set;

public class AsyncPlayerChatEvent extends PlayerEvent {
    private String message;
    private boolean cancelled;
    private String format = "%s";

    public AsyncPlayerChatEvent(Player player, String message) {
        super(player);
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Set<Player> getRecipients() {
        return Collections.emptySet();
    }

    public boolean isCancelled() {
        return cancelled;
    }

    public void setCancelled(boolean cancelled) {
        this.cancelled = cancelled;
    }

    public void setFormat(String format) {
        this.format = format;
    }

    public String getFormat() {
        return format;
    }
}
