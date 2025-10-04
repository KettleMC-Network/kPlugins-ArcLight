package net.kettlemc.kcommon.language;

import io.github.almightysatan.slams.Placeholder;
import net.kettlemc.kessentials.util.AdventureUtil;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * Einheitliche Message-API:
 *  - nur noch UNGESHADETE Placeholder (io.github.almightysatan.slams.Placeholder)
 *  - Overloads für String, Component und AdventureMessage
 */
public class MessageManager {

    /* ======= Direct String ======= */
    public void sendMessage(CommandSender sender, String message) {
        sender.sendMessage(message);
    }

    public void sendMessage(Player player, String message) {
        player.sendMessage(message);
    }

    public void broadcastMessage(String message) {
        if (message == null) {
            return;
        }
        Bukkit.getOnlinePlayers().forEach(player -> player.sendMessage(message));
        Bukkit.getConsoleSender().sendMessage(message);
    }

    /* ======= Kyori Component ======= */
    public void sendMessage(CommandSender sender, Component component) {
        sender.sendMessage(AdventureUtil.componentToLegacy(component));
    }

    public void sendMessage(Player player, Component component) {
        player.sendMessage(AdventureUtil.componentToLegacy(component));
    }

    public void broadcastMessage(Component component) {
        if (component == null) {
            return;
        }
        String legacy = AdventureUtil.componentToLegacy(component);
        Bukkit.getOnlinePlayers().forEach(player -> player.sendMessage(legacy));
        Bukkit.getConsoleSender().sendMessage(legacy);
    }

    /* ======= AdventureMessage (mit SLAMS-Placeholders) ======= */
    public void sendMessage(CommandSender sender, AdventureMessage message, Placeholder... placeholders) {
        sender.sendMessage(AdventureUtil.componentToLegacy(message.value(placeholders)));
    }

    public void sendMessage(Player player, AdventureMessage message, Placeholder... placeholders) {
        player.sendMessage(AdventureUtil.componentToLegacy(message.value(placeholders)));
    }

    public void broadcastMessage(AdventureMessage message, Placeholder... placeholders) {
        if (message == null) {
            return;
        }
        Component component = message.value(placeholders);
        if (component == null) {
            return;
        }
        String legacy = AdventureUtil.componentToLegacy(component);
        Bukkit.getOnlinePlayers().forEach(player -> player.sendMessage(legacy));
        Bukkit.getConsoleSender().sendMessage(legacy);
    }

    /** Klick-/Hover-Variante (z.B. für /home-/warp-Listen). */
    public void sendMessage(
            Player player,
            AdventureMessage baseMessage,
            boolean makeClickable,
            AdventureMessage hoverMessage,
            String command,
            Placeholder... placeholders
    ) {
        Component base = baseMessage.value(placeholders);
        if (makeClickable) {
            base = base
                    .hoverEvent(HoverEvent.showText(hoverMessage.value(placeholders)))
                    .clickEvent(ClickEvent.runCommand(command));
        }
        player.sendMessage(AdventureUtil.componentToLegacy(base));
    }
}
