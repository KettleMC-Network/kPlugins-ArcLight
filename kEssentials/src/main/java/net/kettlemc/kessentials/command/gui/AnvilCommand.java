package net.kettlemc.kessentials.command.gui;

import io.github.almightysatan.slams.Placeholder;
import net.kettlemc.kessentials.Essentials;
import net.kettlemc.kessentials.config.Messages;
import net.kettlemc.kessentials.util.InventoryUtil;
import net.kettlemc.kessentials.util.TabCompleteUtil;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;
import java.util.logging.Level;

public class AnvilCommand implements CommandExecutor, TabCompleter {

    private static final String DEFAULT_TITLE = "Anvil";

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (args.length == 0) {
            if (!(sender instanceof Player)) {
                Essentials.instance().messages().sendMessage(sender, Messages.PLAYER_ONLY);
                return true;
            }

            if (!Essentials.instance().checkPermission(sender, command, false)) {
                Essentials.instance().messages().sendMessage(sender, Messages.NO_PERMISSION);
                return true;
            }

            openAnvil((Player) sender);
            return true;
        }

        if (args.length == 1) {
            if (!Essentials.instance().checkPermission(sender, command, true)) {
                Essentials.instance().messages().sendMessage(sender, Messages.NO_PERMISSION);
                return true;
            }

            Player target = Bukkit.getPlayer(args[0]);
            if (target == null) {
                Essentials.instance().messages().sendMessage(sender, Messages.PLAYER_NOT_FOUND);
                return true;
            }

            if (openAnvil(target)) {
                if (sender != target) {
                    Essentials.instance().messages().sendMessage(sender, Messages.ANVIL_OPENED_OTHER, Placeholder.of("target", (ctx, args1) -> target.getName()));
                }
            } else {
                Essentials.instance().messages().sendMessage(sender, Messages.ANVIL_UNAVAILABLE);
            }
            return true;
        }

        Essentials.instance().messages().sendMessage(sender, Messages.ANVIL_USAGE);
        return true;
    }

    private boolean openAnvil(Player player) {
        if (player == null) {
            return false;
        }

        if (tryNativeOpen(player)) {
            Essentials.instance().messages().sendMessage(player, Messages.ANVIL_OPENED);
            return true;
        }

        try {
            Inventory inventory = createVirtualAnvil();
            if (inventory != null && InventoryUtil.openInventory(player, inventory)) {
                Essentials.instance().messages().sendMessage(player, Messages.ANVIL_OPENED);
                return true;
            }
        } catch (Throwable throwable) {
            Essentials.instance().getLogger().log(Level.WARNING, "Failed to prepare virtual anvil for " + player.getName(), throwable);
        }

        Essentials.instance().messages().sendMessage(player, Messages.ANVIL_UNAVAILABLE);
        Essentials.instance().getLogger().log(Level.WARNING, "Failed to open anvil inventory for " + player.getName());
        return false;
    }

    private boolean tryNativeOpen(Player player) {
        try {
            Method method = player.getClass().getMethod("openAnvil", Location.class, boolean.class);
            method.invoke(player, null, true);
            return true;
        } catch (NoSuchMethodException ignored) {
            return false;
        } catch (ReflectiveOperationException ex) {
            Essentials.instance().getLogger().log(Level.FINEST, "Unable to invoke Player#openAnvil reflectively", ex);
            return false;
        }
    }

    private Inventory createVirtualAnvil() throws ReflectiveOperationException {
        try {
            Class<?> inventoryTypeClass = Class.forName("org.bukkit.inventory.InventoryType");
            Class<? extends Enum> enumClass = inventoryTypeClass.asSubclass(Enum.class);
            Object anvilType = Enum.valueOf(enumClass, "ANVIL");
            Method factory = Bukkit.class.getMethod("createInventory", InventoryHolder.class, inventoryTypeClass, String.class);
            return (Inventory) factory.invoke(null, null, anvilType, DEFAULT_TITLE);
        } catch (ClassNotFoundException ignored) {
            // Try the event inventory type instead.
        }

        try {
            Class<?> eventTypeClass = Class.forName("org.bukkit.event.inventory.InventoryType");
            Class<? extends Enum> enumClass = eventTypeClass.asSubclass(Enum.class);
            Object anvilType = Enum.valueOf(enumClass, "ANVIL");
            Method factory = Bukkit.class.getMethod("createInventory", InventoryHolder.class, eventTypeClass, String.class);
            return (Inventory) factory.invoke(null, null, anvilType, DEFAULT_TITLE);
        } catch (ClassNotFoundException ignored) {
            // Fall through to size-based creation.
        }

        try {
            Method sizedFactory = Bukkit.class.getMethod("createInventory", InventoryHolder.class, int.class, String.class);
            return (Inventory) sizedFactory.invoke(null, null, 9, DEFAULT_TITLE);
        } catch (NoSuchMethodException ignored) {
            return null;
        }
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length == 1) {
            return TabCompleteUtil.onlinePlayers(args[0]);
        }
        return Collections.emptyList();
    }
}
