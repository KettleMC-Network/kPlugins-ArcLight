package net.kettlemc.kcommon.luckperms;

import net.luckperms.api.LuckPerms;
import net.luckperms.api.model.group.Group;
import net.luckperms.api.model.user.User;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.ExecutionException;

/**
 * A utility class for LuckPerms operations.
 */
public class LuckPermsUtil {

    private LuckPermsUtil() {
    }

    /**
     * Get the LuckPerms prefix of a player.
     *
     * @param luckPerms The LuckPerms instance to use.
     * @param player    The player to get the prefix of.
     * @return The LuckPerms prefix of the player or an empty string if the player is not found.
     */
    public static @NotNull String getLuckPermsPrefix(@NotNull LuckPerms luckPerms, @NotNull Player player) {
        User user = luckPerms.getUserManager().getUser(player.getUniqueId());
        if (user == null) {
            return "";
        }
        String prefix = user.getCachedData().getMetaData().getPrefix();
        return prefix == null ? "" : prefix;
    }

    /**
     * Get the LuckPerms suffix of a player.
     *
     * @param luckPerms The LuckPerms instance to use.
     * @param player    The player to get the suffix of.
     * @return The LuckPerms suffix of the player or an empty string  if the player is not found.
     */
    public static @NotNull String getLuckPermsSuffix(@NotNull LuckPerms luckPerms, @NotNull Player player) {
        User user = luckPerms.getUserManager().getUser(player.getUniqueId());
        if (user == null) {
            return "";
        }
        String suffix = user.getCachedData().getMetaData().getSuffix();
        return suffix == null ? "" : suffix;
    }

    /**
     * Get the LuckPerms rank display name of a player.
     *
     * @param luckPerms The LuckPerms instance to use.
     * @param player    The player to get the display name of.
     * @return The rank display name of the player or an empty string if unavailable.
     */
    public static @NotNull String getLuckPermsRankDisplayName(@NotNull LuckPerms luckPerms, @NotNull Player player) {
        User user = luckPerms.getUserManager().getUser(player.getUniqueId());
        if (user == null) {
            try {
                user = luckPerms.getUserManager().loadUser(player.getUniqueId()).get();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return "";
            } catch (ExecutionException e) {
                return "";
            }
        }
        if (user == null) {
            return "";
        }

        var metaData = user.getCachedData().getMetaData();
        if (metaData != null) {
            String userDisplayName = metaData.getMetaValue("displayname");
            if (userDisplayName != null && !userDisplayName.isBlank()) {
                return userDisplayName;
            }
        }

        String primaryGroup = user.getPrimaryGroup();
        if (primaryGroup == null || primaryGroup.isBlank()) {
            return "";
        }

        Group group = luckPerms.getGroupManager().getGroup(primaryGroup);
        if (group == null) {
            try {
                group = luckPerms.getGroupManager().loadGroup(primaryGroup).get();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return "";
            } catch (ExecutionException e) {
                return "";
            }
        }
        if (group == null) {
            return "";
        }

        String displayName = group.getDisplayName();
        return displayName == null ? "" : displayName;
    }

}
