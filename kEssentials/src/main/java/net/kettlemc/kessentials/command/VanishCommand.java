package net.kettlemc.kessentials.command;

import io.github.almightysatan.slams.Placeholder;
import net.kettlemc.kessentials.Essentials;
import net.kettlemc.kessentials.config.Messages;
import net.kettlemc.kessentials.util.TabCompleteUtil;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.metadata.FixedMetadataValue;

import java.util.Collections;
import java.util.List;

public class VanishCommand implements CommandExecutor, TabCompleter {

    private static final String VANISH_META = "vanished";

    private boolean isVanished(Player player) {
        return player.hasMetadata(VANISH_META) && player.getMetadata(VANISH_META).stream().anyMatch(mv -> {
            try { return mv.asBoolean(); } catch (Exception ignored) { return false; }
        });
    }

    private void setVanished(Player player, boolean vanished) {
        player.setMetadata(VANISH_META, new FixedMetadataValue(Essentials.instance(), vanished));
        if (vanished) {
            hideFromAllPlayers(player);
            Essentials.instance().messages().sendMessage(player, Messages.VANISH_VANISHED);
        } else {
            showToAllPlayers(player);
            Essentials.instance().messages().sendMessage(player, Messages.VANISH_UNVANISHED);
        }
    }

    private void hideFromAllPlayers(Player target) {
        for (Player p : Bukkit.getOnlinePlayers()) {
            if (p.equals(target)) continue;
            p.hidePlayer(Essentials.instance(), target);
        }
    }

    private void showToAllPlayers(Player target) {
        for (Player p : Bukkit.getOnlinePlayers()) {
            if (p.equals(target)) continue;
            p.showPlayer(Essentials.instance(), target);
        }
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (!Essentials.instance().checkPermission(sender, command, false)) {
            Essentials.instance().messages().sendMessage(sender, Messages.NO_PERMISSION);
            return true;
        }

        if (args.length == 0) {
            if (!(sender instanceof Player)) {
                Essentials.instance().messages().sendMessage(sender, Messages.PLAYER_ONLY);
                return true;
            }
            Player player = (Player) sender;
            setVanished(player, !isVanished(player));
            return true;
        }

        // target specified
        Player target = Bukkit.getPlayerExact(args[0]);
        if (target == null) {
            Essentials.instance().messages().sendMessage(sender, Messages.PLAYER_NOT_FOUND);
            return true;
        }

        boolean vanish = !isVanished(target);
        setVanished(target, vanish);

        // notify sender about other
        if (sender != target) {
            Essentials.instance().messages().sendMessage(sender, vanish ? Messages.VANISH_VANISHED_OTHER : Messages.VANISH_UNVANISHED_OTHER);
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
