package net.kettlemc.kessentials.util;

import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.util.StringUtil;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public final class TabCompleteUtil {

    private TabCompleteUtil() {
    }

    public static List<String> onlinePlayers() {
        return Bukkit.getOnlinePlayers().stream().map(Player::getName).collect(Collectors.toList());
    }

    public static List<String> onlinePlayers(String token) {
        return copyPartialMatches(token, onlinePlayers());
    }

    public static List<String> onlinePlayers(CommandSender sender, String token) {
        if (!(sender instanceof Player)) {
            return onlinePlayers(token);
        }
        return copyPartialMatches(token, Bukkit.getOnlinePlayers().stream()
                .filter(player -> !player.getUniqueId().equals(((Player) sender).getUniqueId()))
                .map(Player::getName)
                .collect(Collectors.toList()));
    }

    public static List<String> numbers(int min, int max, String token) {
        if (min > max) {
            return Collections.emptyList();
        }
        return copyPartialMatches(token, IntStream.rangeClosed(min, max)
                .mapToObj(String::valueOf)
                .collect(Collectors.toList()));
    }

    public static List<String> copyPartialMatches(String token, Collection<String> values) {
        return StringUtil.copyPartialMatches(token == null ? "" : token, values, new ArrayList<>());
    }
}
