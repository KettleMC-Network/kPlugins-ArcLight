
package net.kettlemc.kessentials.discord.listener;

import io.github.almightysatan.slams.Placeholder;
import net.dv8tion.jda.api.entities.Member;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.kettlemc.kessentials.Essentials;
import net.kettlemc.kessentials.config.DiscordConfiguration;
import net.kettlemc.kessentials.config.Messages;
import org.bukkit.Bukkit;
import org.jetbrains.annotations.NotNull;

import java.util.stream.Collectors;

public final class MessageListener extends ListenerAdapter {

    @Override
    public void onMessageReceived(@NotNull MessageReceivedEvent event) {
        if (!event.isFromGuild() || event.isWebhookMessage()) {
            return;
        }
        if (event.getAuthor().isBot() || event.getAuthor().isSystem()) {
            return;
        }
        if (!DiscordConfiguration.DISCORD_ALLOW_EVERY_CHANNEL_FOR_COMMANDS.getValue()
                && event.getChannel().getIdLong() != DiscordConfiguration.DISCORD_CHANNEL_ID.getValue()) {
            return;
        }

        relayToMinecraft(event);
    }

    private void relayToMinecraft(MessageReceivedEvent event) {
        Member member = event.getMember();
        String rank = DiscordConfiguration.DEFAULT_RANK.getValue();
        if (member != null && !member.getRoles().isEmpty()) {
            rank = member.getRoles().get(0).getName();
        }

        String displayName = event.getAuthor().getName();
        if (member != null && member.getEffectiveName() != null && !member.getEffectiveName().isBlank()) {
            displayName = member.getEffectiveName();
        }

        String message = event.getMessage().getContentDisplay().trim();
        if (message.isEmpty()) {
            message = event.getMessage().getAttachments().stream()
                    .map(attachment -> attachment.getFileName() + " " + attachment.getUrl())
                    .collect(Collectors.joining(", "));
        }

        if (message.isEmpty()) {
            return;
        }

        String finalRank = rank;
        String finalDisplayName = displayName;
        String finalMessage = message;

        Bukkit.getScheduler().runTaskLater(Essentials.instance(), () -> Essentials.instance().messages().broadcastMessage(
                Messages.DISCORD_CHAT_FORMAT_MINECRAFT,
                Placeholder.of("rank", (ctx, args) -> finalRank),
                Placeholder.of("name", (ctx, args) -> finalDisplayName),
                Placeholder.of("message", (ctx, args) -> finalMessage)
        ), 0L);
    }
}
