package net.kettlemc.kessentials.command.gui;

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

public class WorkbenchCommand implements CommandExecutor, TabCompleter {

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

            Player player = (Player) sender;

            if (InventoryUtil.openWorkbench(player, null, true)) {
                Essentials.instance().messages().sendMessage(player, Messages.WORKBENCH_OPENED);
            } else {
                Essentials.instance().messages().sendMessage(player, Messages.INVENTORY_UNAVAILABLE);
            }

        } else if (args.length == 1) {

            if (!Essentials.instance().checkPermission(sender, command, true)) {
                Essentials.instance().messages().sendMessage(sender, Messages.NO_PERMISSION);
                return true;
            }

            Player target = Bukkit.getPlayer(args[0]);

            if (target == null) {
                Essentials.instance().messages().sendMessage(sender, Messages.PLAYER_NOT_FOUND);
                return true;
            }

            if (InventoryUtil.openWorkbench(target, null, true)) {
                Essentials.instance().messages().sendMessage(target, Messages.WORKBENCH_OPENED);
                if (sender != target) {
                    Essentials.instance().messages().sendMessage(sender, Messages.WORKBENCH_OPENED);
                }
            } else {
                Essentials.instance().messages().sendMessage(sender, Messages.INVENTORY_UNAVAILABLE);
            }

        } else {
            Essentials.instance().messages().sendMessage(sender, Messages.PLAYER_NOT_FOUND);
        }

        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length == 1) {
            return TabCompleteUtil.onlinePlayers(args[0]);
        }
        return Collections.emptyList();
    }
}
