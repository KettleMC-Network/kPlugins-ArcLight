
package net.kettlemc.kcommon.language;

import io.github.almightysatan.slams.minimessage.AdventureMessage;
import io.github.almightysatan.slams.Placeholder;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;

/**
 * Schlanke Nachrichtenschicht, die sowohl neue String-/MiniMessage-Aufrufer
 * als auch Legacy-AdventureMessage + Placeholder-Varianten toleriert.
 * Placeholder werden hier bewusst "no-op" behandelt – die eigentliche
 * Ersetzung ist bereits in AdventureMessage.value(...) gekapselt.
 */
public class MessageManager {

    private static final MiniMessage MM = MiniMessage.miniMessage();

    // === Moderne, stringbasierte API ===
    public void sendMessage(CommandSender sender, String rawMiniMessage) {
        if (rawMiniMessage == null) return;
        Component c = MM.deserialize(rawMiniMessage);
        sendComponent(sender, c);
    }

    public void broadcastMessage(String rawMiniMessage) {
        if (rawMiniMessage == null) return;
        Component c = MM.deserialize(rawMiniMessage);
        for (Player p : Bukkit.getOnlinePlayers()) {
            p.sendMessage(c);
        }
        Bukkit.getConsoleSender().sendMessage(c);
    }

    public void broadcastMessage(Component component) {
        if (component == null) return;
        for (Player p : Bukkit.getOnlinePlayers()) {
            p.sendMessage(component);
        }
        Bukkit.getConsoleSender().sendMessage(component);
    }

    private void sendComponent(CommandSender sender, Component c) {
        if (sender instanceof Player) {
            ((Player) sender).sendMessage(c);
        } else {
            sender.sendMessage(c);
        }
    }

    // === Legacy-API mit AdventureMessage & Placeholder (shaded) ===
    public void sendMessage(CommandSender sender, AdventureMessage message, Placeholder... placeholders) {
        // AdventureMessage kümmert sich um Placeholder – hier nur ausgeben
        Component c = message.value(placeholders);
        sendComponent(sender, c);
    }

    // Hovern/Click – der Einfachheit halber senden wir hier nur die Hauptnachricht.
    public void sendMessage(Player player, AdventureMessage message, AdventureMessage hover, String command, Placeholder... placeholders) {
        Component c = message.value(placeholders);
        player.sendMessage(c);
    }

    public void sendMessage(Player player, AdventureMessage message, boolean prefix, AdventureMessage hover, String command, Placeholder... placeholders) {
        Component c = message.value(placeholders);
        player.sendMessage(c);
    }
}
