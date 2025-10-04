package org.bukkit.inventory;

import org.bukkit.Material;

public class ItemStack implements Cloneable {
    private Material type;
    private short durability;

    public ItemStack(Material type) {
        this.type = type;
    }

    public Material getType() {
        return type;
    }

    public void setType(Material type) {
        this.type = type;
    }

    public short getDurability() {
        return durability;
    }

    public void setDurability(short durability) {
        this.durability = durability;
    }

    @Override
    public ItemStack clone() {
        ItemStack stack = new ItemStack(type);
        stack.durability = durability;
        return stack;
    }
}
