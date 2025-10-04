package net.kettlemc.kessentials.discord.listener.bukkit;

import io.github.almightysatan.slams.Placeholder;
import net.dv8tion.jda.api.utils.MarkdownSanitizer;
import net.kettlemc.kcommon.bukkit.BukkitUtil;
import net.kettlemc.kcommon.java.StringUtil;
import net.kettlemc.kcommon.language.AdventureUtil;
import net.kettlemc.kessentials.Essentials;
import net.kettlemc.kessentials.config.DiscordConfiguration;
import net.kettlemc.kessentials.config.Messages;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.ComponentLike;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class DiscordJoinQuitListener implements Listener {

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {

        var bot = Essentials.instance().getDiscordBot();
        if (bot == null) return;

        var messageChannel = bot.getMessageChannelById(DiscordConfiguration.DISCORD_CHANNEL_ID.getValue());
        if (messageChannel == null) {
            Essentials.instance().getLogger().warning("Discord channel not found for join notification.");
            return;
        }

        String channel = StringUtil.stripEmojis(messageChannel.getName()).trim();

        Essentials.instance().messages().sendMessage(event.getPlayer(), Messages.DISCORD_WELCOME_MESSAGE, Placeholder.of("channel", (ctx, args) -> channel));

        String message = prepareDiscordMessage(resolveComponent(event, "joinMessage"), event.getJoinMessage());
        if (message != null && !message.isEmpty()) {
            bot.sendMessage(AdventureUtil.componentToLegacy(Messages.DISCORD_JOIN.value(Placeholder.of("message", (ctx, args) -> message))));
        }
        bot.updateStatusDelayed();
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        var bot = Essentials.instance().getDiscordBot();
        if (bot == null) return;

        String message = prepareDiscordMessage(resolveComponent(event, "quitMessage"), event.getQuitMessage());
        if (message != null && !message.isEmpty()) {
            bot.sendMessage(AdventureUtil.componentToLegacy(Messages.DISCORD_QUIT.value(Placeholder.of("message", (ctx, args) -> message))));
        }
        bot.updateStatusDelayed();
    }

    private Component resolveComponent(Object event, String methodName) {
        try {
            var method = event.getClass().getMethod(methodName);
            Object result = method.invoke(event);
            if (result instanceof Component component) {
                return component;
            }
            if (result instanceof ComponentLike like) {
                return like.asComponent();
            }
            if (result instanceof java.util.Optional<?> optional && optional.isPresent()) {
                var value = optional.get();
                if (value instanceof Component component) {
                    return component;
                }
                if (value instanceof ComponentLike like) {
                    return like.asComponent();
                }
            }
        } catch (NoSuchMethodException ignored) {
            // Ignore, method does not exist on older Bukkit versions.
        } catch (ReflectiveOperationException exception) {
            Essentials.instance().getLogger().finer("Unable to access component message: " + exception.getMessage());
        }
        return null;
    }

    private String prepareDiscordMessage(Component component, String legacyFallback) {
        String resolved = component == null ? null : AdventureUtil.componentToLegacy(component);
        if ((resolved == null || resolved.isEmpty()) && legacyFallback != null && !legacyFallback.isEmpty()) {
            resolved = legacyFallback;
        }

        if (resolved == null || resolved.isEmpty()) {
            return null;
        }

        resolved = StringUtil.stripEmojis(resolved);
        resolved = resolved.replaceAll("<[^>]+>", "");
        resolved = BukkitUtil.stripColor(resolved);
        if (resolved == null || resolved.isEmpty()) {
            return null;
        }

        if (DiscordConfiguration.DISCORD_DISABLE_FORMATTING.getValue()) {
            resolved = MarkdownSanitizer.escape(resolved, true);
        }
        return resolved;
    }
}
