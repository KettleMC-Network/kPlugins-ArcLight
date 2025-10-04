package net.kettlemc.kessentials.util;

import net.kettlemc.kessentials.Essentials;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.logging.Level;

public final class InventoryUtil {

    private static final Method OPEN_INVENTORY_METHOD = findPlayerMethod("openInventory", Inventory.class);
    private static final Method OPEN_WORKBENCH_METHOD = findPlayerMethod("openWorkbench", Location.class, boolean.class);
    private static final Method OPEN_ENCHANTING_METHOD = findPlayerMethod("openEnchanting", Location.class, boolean.class);

    private InventoryUtil() {
    }

    public static ItemStack getItemInHand(Player player) {
        if (player == null) {
            return null;
        }
        try {
            Method method = player.getInventory().getClass().getMethod("getItemInMainHand");
            Object result = method.invoke(player.getInventory());
            if (result instanceof ItemStack) {
                return (ItemStack) result;
            }
        } catch (Throwable ignored) {
        }
        try {
            return player.getItemInHand();
        } catch (Throwable ignored) {
            return null;
        }
    }

    public static boolean openInventory(Player player, Inventory inventory) {
        if (player == null || inventory == null || OPEN_INVENTORY_METHOD == null) {
            return false;
        }
        try {
            OPEN_INVENTORY_METHOD.invoke(player, inventory);
            return true;
        } catch (IllegalAccessException | InvocationTargetException ex) {
            log(Level.FINEST, "Unable to invoke Player#openInventory reflectively", ex.getCause() == null ? ex : ex.getCause());
            return false;
        } catch (Throwable throwable) {
            log(Level.FINEST, "Unexpected error while opening inventory", throwable);
            return false;
        }
    }

    public static boolean openWorkbench(Player player, Location location, boolean force) {
        if (player == null || OPEN_WORKBENCH_METHOD == null) {
            return false;
        }
        try {
            OPEN_WORKBENCH_METHOD.invoke(player, location, force);
            return true;
        } catch (IllegalAccessException | InvocationTargetException ex) {
            log(Level.FINEST, "Unable to invoke Player#openWorkbench reflectively", ex.getCause() == null ? ex : ex.getCause());
            return false;
        } catch (Throwable throwable) {
            log(Level.FINEST, "Unexpected error while opening workbench", throwable);
            return false;
        }
    }

    public static boolean openEnchanting(Player player, Location location, boolean force) {
        if (player == null || OPEN_ENCHANTING_METHOD == null) {
            return false;
        }
        try {
            OPEN_ENCHANTING_METHOD.invoke(player, location, force);
            return true;
        } catch (IllegalAccessException | InvocationTargetException ex) {
            log(Level.FINEST, "Unable to invoke Player#openEnchanting reflectively", ex.getCause() == null ? ex : ex.getCause());
            return false;
        } catch (Throwable throwable) {
            log(Level.FINEST, "Unexpected error while opening enchanting table", throwable);
            return false;
        }
    }

    private static Method findPlayerMethod(String name, Class<?>... parameterTypes) {
        try {
            return Player.class.getMethod(name, parameterTypes);
        } catch (NoSuchMethodException ignored) {
            return null;
        } catch (Throwable throwable) {
            log(Level.FINEST, "Failed to discover Player method '" + name + "'", throwable);
            return null;
        }
    }

    private static void log(Level level, String message, Throwable throwable) {
        Essentials essentials = Essentials.instance();
        if (essentials != null) {
            if (throwable != null) {
                essentials.getLogger().log(level, message, throwable);
            } else {
                essentials.getLogger().log(level, message);
            }
        }
    }
}
