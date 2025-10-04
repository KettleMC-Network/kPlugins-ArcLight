package org.bukkit.event.player;

import org.bukkit.entity.Player;

public class PlayerCommandPreprocessEvent extends PlayerEvent {
    private String message;

    public PlayerCommandPreprocessEvent(Player player, String message) {
        super(player);
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
