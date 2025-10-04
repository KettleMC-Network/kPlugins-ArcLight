package org.bukkit.event.player;

import org.bukkit.entity.Player;

public class PlayerQuitEvent extends PlayerEvent {
    private String quitMessage;
    private Object quitComponent;

    public PlayerQuitEvent(Player player) {
        super(player);
    }

    public String getQuitMessage() {
        return quitMessage;
    }

    public void setQuitMessage(String quitMessage) {
        this.quitMessage = quitMessage;
    }

    @SuppressWarnings("unchecked")
    public <T> T quitMessage() {
        return (T) quitComponent;
    }

    public <T> void quitMessage(T quitMessage) {
        this.quitComponent = quitMessage;
    }
}
