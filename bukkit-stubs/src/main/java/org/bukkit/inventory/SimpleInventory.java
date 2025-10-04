package org.bukkit.inventory;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Basic in-memory inventory implementation that mirrors the behaviour used by
 * the Bukkit helper methods inside the stubs. This makes it easier to run
 * command logic such as /tpa, /home or /warp in unit tests without having to
 * spin up a real server implementation.
 */
public class SimpleInventory implements Inventory {

    private final InventoryHolder holder;
    private final InventoryType type;
    private final String title;
    private final ItemStack[] contents;

    public SimpleInventory(InventoryHolder holder, InventoryType type, String title) {
        this(holder, type, type != null ? type.getDefaultSize() : InventoryType.CHEST.getDefaultSize(), title);
    }

    public SimpleInventory(InventoryHolder holder, int size, String title) {
        this(holder, null, size, title);
    }

    private SimpleInventory(InventoryHolder holder, InventoryType type, int size, String title) {
        this.holder = holder;
        this.type = type;
        this.title = title;
        this.contents = new ItemStack[Math.max(1, size)];
    }

    @Override
    public void setItem(int slot, ItemStack item) {
        if (slot < 0 || slot >= contents.length) {
            return;
        }
        contents[slot] = item;
    }

    @Override
    public ItemStack getItem(int slot) {
        if (slot < 0 || slot >= contents.length) {
            return null;
        }
        return contents[slot];
    }

    @Override
    public InventoryHolder getHolder() {
        return holder;
    }

    @Override
    public InventoryType getType() {
        return type != null ? type : InventoryType.CHEST;
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public int getSize() {
        return contents.length;
    }

    @Override
    public List<ItemStack> getContents() {
        return Collections.unmodifiableList(new ArrayList<>(Arrays.asList(Arrays.copyOf(contents, contents.length))));
    }

    /**
     * Clears the inventory. Provided as a convenience for tests.
     */
    public void clear() {
        Arrays.fill(contents, null);
    }
}
