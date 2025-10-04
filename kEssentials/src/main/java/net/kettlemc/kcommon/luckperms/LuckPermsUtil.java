package net.kettlemc.kcommon.luckperms;

import net.luckperms.api.LuckPerms;
import net.luckperms.api.cacheddata.CachedMetaData;
import net.luckperms.api.model.group.Group;
import net.luckperms.api.model.user.User;
import org.bukkit.entity.Player;

import java.util.Optional;
import java.util.concurrent.ExecutionException;

public class LuckPermsUtil {
    private LuckPermsUtil() {
    }

    public static String getLuckPermsPrefix(LuckPerms api, Player player) {
        CachedMetaData metaData = getMetaData(api, player);
        if (metaData == null) {
            return "";
        }

        String prefix = metaData.getPrefix();
        return prefix == null ? "" : prefix;
    }

    public static String getLuckPermsSuffix(LuckPerms api, Player player) {
        CachedMetaData metaData = getMetaData(api, player);
        if (metaData == null) {
            return "";
        }

        String suffix = metaData.getSuffix();
        return suffix == null ? "" : suffix;
    }

    public static String getLuckPermsRankDisplayName(LuckPerms api, Player player) {
        User user = getUser(api, player);
        if (user == null) {
            return "";
        }

        CachedMetaData metaData = user.getCachedData().getMetaData();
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

        Group group = api.getGroupManager().getGroup(primaryGroup);
        if (group == null) {
            try {
                Optional<Group> loadedGroup = api.getGroupManager().loadGroup(primaryGroup).get();
                group = loadedGroup.orElse(null);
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

    private static CachedMetaData getMetaData(LuckPerms api, Player player) {
        User user = getUser(api, player);
        if (user == null) {
            return null;
        }
        return user.getCachedData().getMetaData();
    }

    private static User getUser(LuckPerms api, Player player) {
        if (api == null || player == null) {
            return null;
        }

        try {
            User user = api.getUserManager().getUser(player.getUniqueId());
            if (user == null) {
                user = api.getUserManager().loadUser(player.getUniqueId()).get();
            }
            return user;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return null;
        } catch (ExecutionException e) {
            return null;
        }
    }
}
