package org.bukkit.event.inventory;

import org.bukkit.event.Event;
import org.bukkit.inventory.Inventory;

public class InventoryClickEvent extends Event {
    private final Inventory inventory;
    private final Inventory clickedInventory;
    private final int slot;
    private boolean cancelled;

    public InventoryClickEvent(Inventory inventory, Inventory clickedInventory, int slot) {
        this.inventory = inventory;
        this.clickedInventory = clickedInventory;
        this.slot = slot;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public Inventory getClickedInventory() {
        return clickedInventory;
    }

    public int getSlot() {
        return slot;
    }

    public void setCancelled(boolean cancelled) {
        this.cancelled = cancelled;
    }

    public boolean isCancelled() {
        return cancelled;
    }
}
