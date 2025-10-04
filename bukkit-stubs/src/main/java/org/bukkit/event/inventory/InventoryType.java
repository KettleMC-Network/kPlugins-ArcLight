package org.bukkit.event.inventory;

public enum InventoryType {
    CHEST,
    HOPPER,
    ANVIL;

    public int getDefaultSize() {
        switch (this) {
            case CHEST:
                return 27;
            case HOPPER:
                return 5;
            case ANVIL:
                return 3;
            default:
                return 9;
        }
    }
}
