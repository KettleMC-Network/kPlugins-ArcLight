package org.bukkit.inventory;

public class PlayerInventory implements Inventory {
    private final ItemStack[] contents = new ItemStack[36];
    private ItemStack helmet;
    private ItemStack chestplate;
    private ItemStack leggings;
    private ItemStack boots;
    private ItemStack itemInHand;
    private ItemStack itemInOffHand;

    @Override
    public void setItem(int slot, ItemStack item) {
        if (slot >= 0 && slot < contents.length) {
            contents[slot] = item;
        }
    }

    @Override
    public ItemStack getItem(int slot) {
        if (slot >= 0 && slot < contents.length) {
            return contents[slot];
        }
        return null;
    }

    @Override
    public InventoryHolder getHolder() {
        return null;
    }

    @Override
    public InventoryType getType() {
        return InventoryType.CHEST;
    }

    @Override
    public String getTitle() {
        return "PlayerInventory";
    }

    @Override
    public int getSize() {
        return contents.length;
    }

    @Override
    public java.util.List<ItemStack> getContents() {
        return java.util.Arrays.asList(contents);
    }

    public ItemStack getHelmet() {
        return helmet;
    }

    public void setHelmet(ItemStack helmet) {
        this.helmet = helmet;
    }

    public ItemStack getChestplate() {
        return chestplate;
    }

    public void setChestplate(ItemStack chestplate) {
        this.chestplate = chestplate;
    }

    public ItemStack getLeggings() {
        return leggings;
    }

    public void setLeggings(ItemStack leggings) {
        this.leggings = leggings;
    }

    public ItemStack getBoots() {
        return boots;
    }

    public void setBoots(ItemStack boots) {
        this.boots = boots;
    }

    public ItemStack getItemInHand() {
        return itemInHand;
    }

    public void setItemInHand(ItemStack itemInHand) {
        this.itemInHand = itemInHand;
    }

    public ItemStack getItemInOffHand() {
        return itemInOffHand;
    }

    public void setItemInOffHand(ItemStack itemInOffHand) {
        this.itemInOffHand = itemInOffHand;
    }
}
