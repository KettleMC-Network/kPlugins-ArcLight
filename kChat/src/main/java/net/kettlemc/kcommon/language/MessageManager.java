package net.kettlemc.kcommon.language;

import io.github.almightysatan.slams.Placeholder;
import net.kettlemc.kcommon.language.AdventureUtil;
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
        Bukkit.getServer().broadcastMessage(message);
    }

    /* ======= Kyori Component ======= */
    public void sendMessage(CommandSender sender, Component component) {
        sender.sendMessage(AdventureUtil.componentToLegacy(component));
    }

    public void sendMessage(Player player, Component component) {
        player.sendMessage(AdventureUtil.componentToLegacy(component));
    }

    public void broadcastMessage(Component component) {
        Bukkit.getServer().broadcastMessage(AdventureUtil.componentToLegacy(component));
    }

    /* ======= AdventureMessage (mit SLAMS-Placeholders) ======= */
    public void sendMessage(CommandSender sender, AdventureMessage message, Placeholder... placeholders) {
        sender.sendMessage(AdventureUtil.componentToLegacy(message.value(placeholders)));
    }

    public void sendMessage(Player player, AdventureMessage message, Placeholder... placeholders) {
        player.sendMessage(AdventureUtil.componentToLegacy(message.value(placeholders)));
    }

    public void broadcastMessage(AdventureMessage message, Placeholder... placeholders) {
        Bukkit.getServer().broadcastMessage(AdventureUtil.componentToLegacy(message.value(placeholders)));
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
