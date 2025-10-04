package org.bukkit.event.block;

import org.bukkit.entity.Player;
import org.bukkit.event.Event;

public class BlockBreakEvent extends Event {
    private boolean cancelled;
    private final Player player;

    public BlockBreakEvent(Player player) {
        this.player = player;
    }

    public boolean isCancelled() {
        return cancelled;
    }

    public void setCancelled(boolean cancelled) {
        this.cancelled = cancelled;
    }

    public Player getPlayer() {
        return player;
    }
}
