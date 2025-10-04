package net.kettlemc.kessentials.command;

import net.kettlemc.kessentials.Essentials;
import net.kettlemc.kessentials.config.Messages;
import net.kettlemc.kessentials.util.InventoryUtil;
import net.kettlemc.kessentials.util.TabCompleteUtil;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.InventoryHolder;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;
import java.util.logging.Level;

public class ArmorSeeCommand implements CommandExecutor, TabCompleter {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (!Essentials.instance().checkPermission(sender, command, true)) {
            Essentials.instance().messages().sendMessage(sender, Messages.NO_PERMISSION);
            return true;
        }

        if (!(sender instanceof Player)) {
            Essentials.instance().messages().sendMessage(sender, Messages.PLAYER_ONLY);
            return true;
        }

        if (args.length == 0) {
            Essentials.instance().messages().sendMessage(sender, Messages.ARMOR_USAGE);
            return true;
        }

        Player target = Bukkit.getPlayer(args[0]);

        if (target == null) {
            Essentials.instance().messages().sendMessage(sender, Messages.ARMOR_USAGE);
            return true;
        }

        Inventory inventory = createArmorInventory(target);
        if (inventory == null) {
            Essentials.instance().messages().sendMessage(sender, Messages.INVENTORY_UNAVAILABLE);
            return true;
        }

        inventory.setItem(0, cloneOrAir(target.getInventory().getHelmet()));
        inventory.setItem(1, cloneOrAir(target.getInventory().getChestplate()));
        inventory.setItem(2, cloneOrAir(target.getInventory().getLeggings()));
        inventory.setItem(3, cloneOrAir(target.getInventory().getBoots()));
        inventory.setItem(4, cloneOrAir(target.getInventory().getItemInOffHand()));

        if (!InventoryUtil.openInventory((Player) sender, inventory)) {
            Essentials.instance().messages().sendMessage(sender, Messages.INVENTORY_UNAVAILABLE);
        }

        return true;
    }

    private ItemStack cloneOrAir(ItemStack original) {
        if (original == null || original.getType() == Material.AIR) {
            return new ItemStack(Material.AIR);
        }
        return original.clone();
    }

    private Inventory createArmorInventory(Player target) {
        ArmorInventoryHolder holder = new ArmorInventoryHolder(target);
        String title = target.getName() + "'s Armor";
        try {
            Class<?> typeClass = Class.forName("org.bukkit.event.inventory.InventoryType");
            Class<? extends Enum> enumClass = typeClass.asSubclass(Enum.class);
            Object hopper = Enum.valueOf(enumClass, "HOPPER");
            return (Inventory) Bukkit.class.getMethod("createInventory", InventoryHolder.class, typeClass, String.class)
                    .invoke(null, holder, hopper, title);
        } catch (ClassNotFoundException ignored) {
            // Fallback to a regular chest-sized inventory if the enum is unavailable.
        } catch (Throwable throwable) {
            Essentials.instance().getLogger().log(Level.FINEST, "Failed to create hopper inventory for armor view", throwable);
        }
        try {
            Method sizedFactory = Bukkit.class.getMethod("createInventory", InventoryHolder.class, int.class, String.class);
            return (Inventory) sizedFactory.invoke(null, holder, 9, title);
        } catch (Throwable throwable) {
            Essentials.instance().getLogger().log(Level.FINEST, "Failed to create sized inventory for armor view", throwable);
            return null;
        }
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length != 1) {
            return Collections.emptyList();
        }
        return TabCompleteUtil.onlinePlayers(args[0]);

    }

    public static class ArmorInventoryHolder implements InventoryHolder {

        private final Player player;

        public ArmorInventoryHolder(Player player) {
            this.player = player;
        }

        @Override
        public Inventory getInventory() {
            return null;
        }

        public Player player() {
            return player;
        }
    }

}
