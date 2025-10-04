package org.bukkit;

import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.command.PluginCommand;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.InventoryType;
import org.bukkit.inventory.SimpleInventory;
import org.bukkit.plugin.PluginManager;
import org.bukkit.scheduler.BukkitScheduler;

import java.util.*;

/**
 * Extremely small stub of the static Bukkit access class used for compilation only.
 */
public final class Bukkit {
    private static final Server SERVER = new SimpleServer();
    private static final Map<String, PluginCommand> COMMANDS = new HashMap<>();
    private static final Map<UUID, Player> PLAYERS = new HashMap<>();
    private static final Map<String, World> WORLDS = new HashMap<>();

    private Bukkit() {
    }

    public static Server getServer() {
        return SERVER;
    }

    public static PluginManager getPluginManager() {
        return SERVER.getPluginManager();
    }

    public static BukkitScheduler getScheduler() {
        return SERVER.getScheduler();
    }

    public static Collection<Player> getOnlinePlayers() {
        return Collections.unmodifiableCollection(PLAYERS.values());
    }

    public static ConsoleCommandSender getConsoleSender() {
        return SERVER.getConsoleSender();
    }

    public static Player getPlayer(String name) {
        return PLAYERS.values().stream()
                .filter(p -> p.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    public static Player getPlayerExact(String name) {
        return getPlayer(name);
    }

    public static Player getPlayer(UUID uniqueId) {
        return PLAYERS.get(uniqueId);
    }

    public static void registerPlayer(Player player) {
        if (player != null) {
            PLAYERS.put(player.getUniqueId(), player);
        }
    }

    public static void unregisterPlayer(Player player) {
        if (player != null) {
            PLAYERS.remove(player.getUniqueId());
        }
    }

    public static List<World> getWorlds() {
        return new ArrayList<>(WORLDS.values());
    }

    public static World getWorld(String name) {
        return WORLDS.get(name);
    }

    public static void registerWorld(World world) {
        if (world != null) {
            WORLDS.put(world.getName(), world);
        }
    }

    public static Inventory createInventory(InventoryHolder holder, InventoryType type, String title) {
        return new SimpleInventory(holder, type, title);
    }

    public static Inventory createInventory(InventoryHolder holder, org.bukkit.event.inventory.InventoryType type, String title) {
        InventoryType mapped = InventoryType.valueOf(type.name());
        return createInventory(holder, mapped, title);
    }

    public static Inventory createInventory(InventoryHolder holder, int size, String title) {
        return new SimpleInventory(holder, size, title);
    }

    public static PluginCommand getPluginCommand(String name) {
        return COMMANDS.get(name.toLowerCase(Locale.ROOT));
    }

    public static void registerPluginCommand(String name, PluginCommand command) {
        if (name != null && command != null) {
            COMMANDS.put(name.toLowerCase(Locale.ROOT), command);
        }
    }

    public static int broadcastMessage(String message) {
        return SERVER.broadcastMessage(message);
    }

}
