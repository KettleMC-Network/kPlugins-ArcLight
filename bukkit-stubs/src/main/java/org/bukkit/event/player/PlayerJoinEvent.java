package org.bukkit.event.player;

import org.bukkit.entity.Player;

public class PlayerJoinEvent extends PlayerEvent {
    private String joinMessage;
    private Object joinComponent;

    public PlayerJoinEvent(Player player) {
        super(player);
    }

    public String getJoinMessage() {
        return joinMessage;
    }

    public void setJoinMessage(String joinMessage) {
        this.joinMessage = joinMessage;
    }

    @SuppressWarnings("unchecked")
    public <T> T joinMessage() {
        return (T) joinComponent;
    }

    public <T> void joinMessage(T joinMessage) {
        this.joinComponent = joinMessage;
    }
}
