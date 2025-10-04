package net.kettlemc.kcommon.bukkit;

import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.permissions.PermissionAttachmentInfo;

public class BukkitUtil {
    public static String stripColor(String s) { return s == null ? "" : ChatColor.stripColor(s); }
    public static int getPermissionAmount(Player player, String basePermission) {
        if (player == null || basePermission == null) return 0;
        String prefix = basePermission.endsWith(".") ? basePermission : (basePermission + ".");
        int max = 0;
        for (PermissionAttachmentInfo pai : player.getEffectivePermissions()) {
            String name = pai.getPermission();
            if (name.startsWith(prefix)) {
                String tail = name.substring(prefix.length());
                try { max = Math.max(max, Integer.parseInt(tail)); } catch (NumberFormatException ignored) {}
            }
        }
        return max;
    }
}
