package net.kettlemc.kessentials.command;

import net.kettlemc.kessentials.Essentials;
import net.kettlemc.kessentials.config.Messages;
import net.kettlemc.kessentials.util.InventoryUtil;
import net.kettlemc.kessentials.util.TabCompleteUtil;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

import java.util.Collections;
import java.util.List;

public class InventorySeeCommand implements CommandExecutor, TabCompleter {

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
            Essentials.instance().messages().sendMessage(sender, Messages.INVENTORY_USAGE);
            return true;
        }

        Player target = Bukkit.getPlayer(args[0]);

        if (target == null) {
            Essentials.instance().messages().sendMessage(sender, Messages.INVENTORY_USAGE);
            return true;
        }

        if (!InventoryUtil.openInventory((Player) sender, target.getInventory())) {
            Essentials.instance().messages().sendMessage(sender, Messages.INVENTORY_UNAVAILABLE);
        }

        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length != 1) {
            return Collections.emptyList();
        }
        return TabCompleteUtil.onlinePlayers(args[0]);
    }
}
