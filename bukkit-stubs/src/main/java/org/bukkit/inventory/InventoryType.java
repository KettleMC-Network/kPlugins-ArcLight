package org.bukkit.inventory;

public enum InventoryType {
    CHEST(27),
    HOPPER(5),
    ANVIL(3);

    private final int defaultSize;

    InventoryType(int defaultSize) {
        this.defaultSize = defaultSize;
    }

    public int getDefaultSize() {
        return defaultSize;
    }
}
