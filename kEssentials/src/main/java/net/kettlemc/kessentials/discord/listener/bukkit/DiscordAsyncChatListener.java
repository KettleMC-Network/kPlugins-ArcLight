package net.kettlemc.kessentials.discord.listener.bukkit;

import net.dv8tion.jda.api.utils.MarkdownSanitizer;
import net.kettlemc.kcommon.bukkit.BukkitUtil;
import net.kettlemc.kcommon.luckperms.LuckPermsUtil;
import net.kettlemc.kessentials.Essentials;
import net.kettlemc.kessentials.config.DiscordConfiguration;
import net.kettlemc.kessentials.config.Messages;
import net.luckperms.api.LuckPermsProvider;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

public class DiscordAsyncChatListener implements Listener {

    @EventHandler
    public void onChat(AsyncPlayerChatEvent event) {
        // Don't send the message if it's cancelled (for example, if the player is muted)
        if (event.isCancelled())
            return;

        // Get the player's rank information
        var luckPerms = LuckPermsProvider.get();
        String rankDisplayName = BukkitUtil.stripColor(LuckPermsUtil.getLuckPermsRankDisplayName(luckPerms, event.getPlayer()));
        String prefix = BukkitUtil.stripColor(LuckPermsUtil.getLuckPermsPrefix(luckPerms, event.getPlayer()));

        String rank = !rankDisplayName.isEmpty() ? rankDisplayName : prefix;
        if (rank.isEmpty()) {
            rank = DiscordConfiguration.DEFAULT_RANK.getValue();
        }

        boolean disableFormatting = DiscordConfiguration.DISCORD_DISABLE_FORMATTING.getValue();

        // Prepare player name and message
        String nameSource = BukkitUtil.stripColor(event.getPlayer().getDisplayName());
        String name = disableFormatting ? MarkdownSanitizer.escape(nameSource, true) : nameSource;

        String chatMessageSource = BukkitUtil.stripColor(event.getMessage());
        String chatMessage = disableFormatting ? MarkdownSanitizer.escape(chatMessageSource, true) : chatMessageSource;

        if (disableFormatting) {
            rank = MarkdownSanitizer.escape(rank, true);
        }

        String message = buildDiscordMessage(rank, name, chatMessage, disableFormatting);

        var bot = Essentials.instance().getDiscordBot();
        if (bot != null) {
            bot.sendMessage(message);
        }
    }

    private String buildDiscordMessage(String rank, String playerName, String chatMessage, boolean disableFormatting) {
        String template = Messages.DISCORD_CHAT_FORMAT.toString();
        if (disableFormatting) {
            template = template.replace("**", "");
        }
        return template
                .replace("<rank>", rank)
                .replace("<player>", playerName)
                .replace("<message>", chatMessage);
    }
}
