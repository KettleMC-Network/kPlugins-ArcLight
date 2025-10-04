package org.bukkit.entity;

import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;

import java.util.Set;
import java.util.List;
import java.util.UUID;

public interface Player extends CommandSender {
    @Override
    String getName();

    UUID getUniqueId();

    Location getLocation();

    boolean teleport(Location location);

    World getWorld();

    PlayerInventory getInventory();

    Inventory getEnderChest();

    org.bukkit.inventory.ItemStack getItemInHand();

    @Override
    void sendMessage(String message);

    boolean performCommand(String command);

    boolean isFlying();

    boolean isOnline();

    void setFlying(boolean flying);

    boolean getAllowFlight();

    void setAllowFlight(boolean allowFlight);

    void setFlySpeed(float speed);

    float getFlySpeed();

    void setWalkSpeed(float speed);

    float getWalkSpeed();

    void setGameMode(GameMode mode);

    void setHealth(double health);

    double getHealth();

    double getMaxHealth();

    void setMaxHealth(double maxHealth);

    void setFoodLevel(int level);

    int getFoodLevel();

    void setSaturation(float saturation);

    float getSaturation();

    void setFireTicks(int fireTicks);

    int getFireTicks();

    void hidePlayer(Plugin plugin, Player player);

    void showPlayer(Plugin plugin, Player player);

    void openInventory(Inventory inventory);

    void openWorkbench(Location location, boolean force);

    void openEnchanting(Location location, boolean force);

    void setMetadata(String key, MetadataValue value);

    boolean hasMetadata(String key);

    List<MetadataValue> getMetadata(String key);

    void removeMetadata(String key, Plugin plugin);

    Set<org.bukkit.permissions.PermissionAttachmentInfo> getEffectivePermissions();

    String getDisplayName();

    void setDisplayName(String displayName);
}
