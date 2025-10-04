package org.bukkit.inventory;

import org.bukkit.inventory.InventoryHolder;

import java.util.List;

public interface Inventory {
    void setItem(int slot, ItemStack item);

    ItemStack getItem(int slot);

    InventoryHolder getHolder();

    InventoryType getType();

    String getTitle();

    int getSize();

    List<ItemStack> getContents();
}
