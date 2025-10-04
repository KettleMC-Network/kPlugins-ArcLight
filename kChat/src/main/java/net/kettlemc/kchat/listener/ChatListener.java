package net.kettlemc.kchat.listener;

import net.kettlemc.kchat.config.Configuration;
import net.kettlemc.kchat.util.Util;
import net.kettlemc.kcommon.luckperms.LuckPermsUtil;
import org.bukkit.ChatColor;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

public class ChatListener implements Listener {

    // kChat/src/main/java/net/kettlemc/kchat/listener/ChatListener.java
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onChat(AsyncPlayerChatEvent e) {
        String prefix = LuckPermsUtil.getLuckPermsPrefix(e.getPlayer(), Configuration.DEFAULT_PREFIX.getValue());
        String suffix = LuckPermsUtil.getLuckPermsSuffix(e.getPlayer(), Configuration.DEFAULT_SUFFIX.getValue());
        String rankDisplayName = prefix;

        String format = Configuration.CHAT_FORMAT.getValue();
        if (Util.placeholderApiInstalled()) {
            format = LuckPermsUtil.applyPlaceholders(e.getPlayer(), format);
        }

        format = format
                .replace("%prefix%", prefix)
                .replace("%suffix%", suffix)
                .replace("%player%", "%1$s")
                .replace("%message%", "%2$s");

        if (rankDisplayName.isBlank()) {
            format = format.replaceAll("%rank_display_name%\\s*&8\\|\\s*", "");
            format = format.replace("%rank_display_name%", "");
        } else {
            format = format.replace("%rank_display_name%", rankDisplayName);
        }

        // >>> Wichtig: Vanilla-Ausgabe abschalten
        e.setCancelled(true);

        String out = String.format(
                ChatColor.translateAlternateColorCodes('&', format),
                e.getPlayer().getDisplayName(), e.getMessage()
        );

        // an alle vorgesehenen Empfänger schicken (wie Vanilla)
        e.getRecipients().forEach(r -> r.sendMessage(out));
        org.bukkit.Bukkit.getConsoleSender().sendMessage(out);
    }

}
