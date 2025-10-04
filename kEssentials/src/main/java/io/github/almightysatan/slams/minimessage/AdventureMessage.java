
package io.github.almightysatan.slams.minimessage;

import net.kettlemc.kessentials.libs.io.github.almightysatan.slams.Placeholder; // shaded
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;

/**
 * Minimaler Wrapper, der sowohl ohne Placeholder als auch mit (shaded/unshaded)
 * kompiliert und ein Component zurückliefert.
 */
public final class AdventureMessage {

    private final String mini;

    private AdventureMessage(String miniMessage) {
        this.mini = miniMessage == null ? "" : miniMessage;
    }

    public static AdventureMessage of(String miniMessage) {
        return new AdventureMessage(miniMessage);
    }

    public Component value() {
        return MiniMessage.miniMessage().deserialize(mini);
    }

    public Component value(Placeholder... placeholders) {
        // Placeholder werden hier nicht ausgewertet – wir geben die Basis zurück.
        return value();
    }

    // Overload für unrelocated Placeholder
    public Component value(io.github.almightysatan.slams.Placeholder... placeholders) {
        return value();
    }

    @Override
    public String toString() {
        return mini;
    }
}
