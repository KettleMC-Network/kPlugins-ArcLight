package org.bukkit.entity;

import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryType;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.SimpleInventory;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.permissions.PermissionAttachmentInfo;
import org.bukkit.plugin.Plugin;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/**
 * Simple in-memory implementation of the {@link Player} interface intended for
 * use with the Bukkit stubs. It keeps track of player state that is commonly
 * touched by kEssentials commands (teleportation, homes, warps, permissions,
 * etc.) so unit tests can exercise the logic without a running server.
 */
public class SimplePlayer implements Player {

    private final UUID uniqueId;
    private final PlayerInventory inventory = new PlayerInventory();
    private final Inventory enderChest;
    private final List<String> messages = new ArrayList<>();
    private final List<String> executedCommands = new ArrayList<>();
    private final Set<PermissionAttachmentInfo> permissions = new CopyOnWriteArraySet<>();
    private final Map<String, List<MetadataValue>> metadata = new ConcurrentHashMap<>();
    private final Set<Player> hiddenPlayers = new CopyOnWriteArraySet<>();

    private String name;
    private String displayName;
    private Location location;
    private boolean flying;
    private boolean allowFlight;
    private float flySpeed = 0.1f;
    private float walkSpeed = 0.2f;
    private double health = 20.0;
    private double maxHealth = 20.0;
    private int foodLevel = 20;
    private float saturation = 5f;
    private int fireTicks;
    private boolean op;
    private GameMode gameMode = GameMode.SURVIVAL;
    private Inventory lastOpenedInventory;

    public SimplePlayer(String name, World world) {
        this(name, UUID.randomUUID(), new Location(world, 0, 0, 0));
    }

    public SimplePlayer(String name, UUID uniqueId, Location location) {
        this.name = name;
        this.displayName = name;
        this.uniqueId = uniqueId != null ? uniqueId : UUID.randomUUID();
        this.location = location;
        this.enderChest = new SimpleInventory(null, InventoryType.CHEST, name + " Ender Chest");
        if (location != null && location.getWorld() != null) {
            Bukkit.registerWorld(location.getWorld());
        }
        Bukkit.registerPlayer(this);
    }

    @Override
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
        if (displayName == null) {
            displayName = name;
        }
    }

    @Override
    public UUID getUniqueId() {
        return uniqueId;
    }

    @Override
    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    @Override
    public boolean teleport(Location location) {
        this.location = location;
        return true;
    }

    @Override
    public World getWorld() {
        return location != null ? location.getWorld() : null;
    }

    @Override
    public PlayerInventory getInventory() {
        return inventory;
    }

    @Override
    public Inventory getEnderChest() {
        return enderChest;
    }

    @Override
    public ItemStack getItemInHand() {
        return inventory.getItemInHand();
    }

    @Override
    public void sendMessage(String message) {
        messages.add(message);
    }

    @Override
    public boolean performCommand(String command) {
        executedCommands.add(command);
        return Bukkit.getServer().dispatchCommand(this, command);
    }

    @Override
    public boolean isFlying() {
        return flying;
    }

    @Override
    public void setFlying(boolean flying) {
        this.flying = flying;
    }

    @Override
    public boolean isOnline() {
        return true;
    }

    @Override
    public boolean getAllowFlight() {
        return allowFlight;
    }

    @Override
    public void setAllowFlight(boolean allowFlight) {
        this.allowFlight = allowFlight;
    }

    @Override
    public void setFlySpeed(float speed) {
        this.flySpeed = speed;
    }

    @Override
    public float getFlySpeed() {
        return flySpeed;
    }

    @Override
    public void setWalkSpeed(float speed) {
        this.walkSpeed = speed;
    }

    @Override
    public float getWalkSpeed() {
        return walkSpeed;
    }

    @Override
    public void setGameMode(GameMode mode) {
        this.gameMode = mode;
    }

    public GameMode getGameMode() {
        return gameMode;
    }

    @Override
    public void setHealth(double health) {
        this.health = Math.max(0, Math.min(health, maxHealth));
    }

    @Override
    public double getHealth() {
        return health;
    }

    @Override
    public double getMaxHealth() {
        return maxHealth;
    }

    @Override
    public void setMaxHealth(double maxHealth) {
        this.maxHealth = Math.max(1.0, maxHealth);
        if (health > this.maxHealth) {
            health = this.maxHealth;
        }
    }

    @Override
    public void setFoodLevel(int level) {
        this.foodLevel = Math.max(0, Math.min(level, 20));
    }

    @Override
    public int getFoodLevel() {
        return foodLevel;
    }

    @Override
    public void setSaturation(float saturation) {
        this.saturation = Math.max(0, saturation);
    }

    @Override
    public float getSaturation() {
        return saturation;
    }

    @Override
    public void setFireTicks(int fireTicks) {
        this.fireTicks = Math.max(0, fireTicks);
    }

    @Override
    public int getFireTicks() {
        return fireTicks;
    }

    @Override
    public void hidePlayer(Plugin plugin, Player player) {
        hiddenPlayers.add(player);
    }

    @Override
    public void showPlayer(Plugin plugin, Player player) {
        hiddenPlayers.remove(player);
    }

    public boolean isHidden(Player player) {
        return hiddenPlayers.contains(player);
    }

    @Override
    public void openInventory(Inventory inventory) {
        this.lastOpenedInventory = inventory;
    }

    @Override
    public void openWorkbench(Location location, boolean force) {
        this.lastOpenedInventory = new SimpleInventory(null, InventoryType.CHEST, "Workbench");
    }

    @Override
    public void openEnchanting(Location location, boolean force) {
        this.lastOpenedInventory = new SimpleInventory(null, InventoryType.ANVIL, "Enchanting");
    }

    public Inventory getLastOpenedInventory() {
        return lastOpenedInventory;
    }

    @Override
    public void setMetadata(String key, MetadataValue value) {
        metadata.computeIfAbsent(key, k -> new ArrayList<>()).add(value);
    }

    @Override
    public boolean hasMetadata(String key) {
        List<MetadataValue> values = metadata.get(key);
        return values != null && !values.isEmpty();
    }

    @Override
    public List<MetadataValue> getMetadata(String key) {
        return metadata.getOrDefault(key, Collections.emptyList());
    }

    @Override
    public void removeMetadata(String key, Plugin plugin) {
        metadata.remove(key);
    }

    @Override
    public Set<PermissionAttachmentInfo> getEffectivePermissions() {
        return Collections.unmodifiableSet(permissions);
    }

    public SimplePlayer setPermission(String permission, boolean value) {
        permissions.removeIf(info -> info.getPermission().equalsIgnoreCase(permission));
        permissions.add(new PermissionAttachmentInfo(this, permission, value));
        return this;
    }

    @Override
    public String getDisplayName() {
        return displayName != null ? displayName : name;
    }

    @Override
    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public boolean hasPermission(String permission) {
        return permissions.stream()
                .filter(info -> info.getPermission().equalsIgnoreCase(permission))
                .map(PermissionAttachmentInfo::getValue)
                .findFirst()
                .orElseGet(() -> isOp());
    }

    @Override
    public boolean isOp() {
        return op;
    }

    @Override
    public void setOp(boolean value) {
        this.op = value;
    }

    public List<String> getSentMessages() {
        return Collections.unmodifiableList(messages);
    }

    public List<String> getExecutedCommands() {
        return Collections.unmodifiableList(executedCommands);
    }

    @Override
    public String toString() {
        return "SimplePlayer{" +
                "name='" + name + '\'' +
                ", uniqueId=" + uniqueId +
                '}';
    }
}
