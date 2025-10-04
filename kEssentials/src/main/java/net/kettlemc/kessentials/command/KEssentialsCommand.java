package net.kettlemc.kessentials.command;

import net.kettlemc.kessentials.Essentials;
import net.kettlemc.kessentials.config.Configuration;
import net.kettlemc.kessentials.config.Messages;
import net.kettlemc.kessentials.util.TabCompleteUtil;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import java.util.Collections;
import java.util.List;

public class KEssentialsCommand implements CommandExecutor, TabCompleter {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length >= 1) {
            if (args[0].equalsIgnoreCase("reload")) {
                Configuration.unload();

                Essentials.instance().messages().sendMessage(sender, Messages.reload() && Configuration.load() ? Messages.RELOAD_SUCCESS : Messages.RELOAD_FAIL);
            }
        }

        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length == 0) {
            return Collections.singletonList("reload");
        }
        if (args.length == 1) {
            return TabCompleteUtil.copyPartialMatches(args[0], Collections.singletonList("reload"));
        }
        return Collections.emptyList();
    }
}
