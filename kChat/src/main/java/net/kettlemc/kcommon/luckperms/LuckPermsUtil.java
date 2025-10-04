package net.kettlemc.kcommon.luckperms;

import me.clip.placeholderapi.PlaceholderAPI;
import net.luckperms.api.LuckPerms;
import net.luckperms.api.LuckPermsProvider;
import net.luckperms.api.cacheddata.CachedMetaData;
import net.luckperms.api.model.group.Group;
import net.luckperms.api.model.user.User;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.Optional;
import java.util.concurrent.ExecutionException;
import java.util.function.Function;

public class LuckPermsUtil {

    private static final String PREFIX_PLACEHOLDER = "%luckperms_prefix%";
    private static final String SUFFIX_PLACEHOLDER = "%luckperms_suffix%";

    private LuckPermsUtil() {
    }

    public static String getLuckPermsPrefix(Player player, String defaultValue) {
        return resolveLuckPermsValue(player, PREFIX_PLACEHOLDER, defaultValue, CachedMetaData::getPrefix);
    }

    public static String getLuckPermsSuffix(Player player, String defaultValue) {
        return resolveLuckPermsValue(player, SUFFIX_PLACEHOLDER, defaultValue, CachedMetaData::getSuffix);
    }

    public static String getLuckPermsRankDisplayName(Player player, String defaultValue) {
        String fallback = defaultValue == null ? "" : defaultValue;
        if (player == null) {
            return fallback;
        }

        try {
            LuckPerms luckPerms = LuckPermsProvider.get();
            if (luckPerms == null) {
                return fallback;
            }

            User user = luckPerms.getUserManager().getUser(player.getUniqueId());
            if (user == null) {
                user = luckPerms.getUserManager().loadUser(player.getUniqueId()).get();
            }
            if (user == null) {
                return fallback;
            }

            CachedMetaData meta = user.getCachedData().getMetaData();
            if (meta != null) {
                String userDisplayName = meta.getMetaValue("displayname");
                if (userDisplayName != null && !userDisplayName.isBlank()) {
                    return userDisplayName;
                }
            }

            String primaryGroup = user.getPrimaryGroup();
            if (primaryGroup == null || primaryGroup.isBlank()) {
                return fallback;
            }

            Group group = luckPerms.getGroupManager().getGroup(primaryGroup);
            if (group == null) {
                Optional<Group> loaded = luckPerms.getGroupManager().loadGroup(primaryGroup).get();
                group = loaded.orElse(null);
            }
            if (group == null) {
                return fallback;
            }

            String displayName = group.getDisplayName();
            if (displayName != null && !displayName.isBlank()) {
                return displayName;
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return fallback;
        } catch (ExecutionException | IllegalStateException ignored) {
            return fallback;
        }

        return fallback;
    }

    public static String applyPlaceholders(Player player, String input) {
        if (input == null || input.isEmpty() || player == null) {
            return input == null ? "" : input;
        }
        if (placeholderApiInstalled()) {
            return PlaceholderAPI.setPlaceholders(player, input);
        }
        return input;
    }

    private static String resolveLuckPermsValue(Player player, String placeholder, String defaultValue,
                                                Function<CachedMetaData, String> resolver) {
        if (player == null) {
            return defaultValue == null ? "" : defaultValue;
        }

        String metaValue = resolveLuckPermsMeta(player, resolver);
        if (metaValue != null && !metaValue.isEmpty()) {
            return metaValue;
        }

        if (placeholderApiInstalled()) {
            String resolved = PlaceholderAPI.setPlaceholders(player, placeholder);
            if (resolved != null && !resolved.equals(placeholder) && !resolved.isEmpty()) {
                return resolved;
            }
        }

        return defaultValue == null ? "" : defaultValue;
    }

    private static String resolveLuckPermsMeta(Player player, Function<CachedMetaData, String> resolver) {
        try {
            LuckPerms luckPerms = LuckPermsProvider.get();
            if (luckPerms == null) {
                return null;
            }

            User user = luckPerms.getUserManager().getUser(player.getUniqueId());
            if (user == null) {
                user = luckPerms.getUserManager().loadUser(player.getUniqueId()).get();
            }
            if (user == null) {
                return null;
            }

            CachedMetaData meta = user.getCachedData().getMetaData();
            if (meta == null) {
                return null;
            }

            String value = resolver.apply(meta);
            return value == null || value.isEmpty() ? null : value;
        } catch (IllegalStateException | InterruptedException | ExecutionException ignored) {
            return null;
        }
    }

    private static boolean placeholderApiInstalled() {
        return Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null;
    }

}
