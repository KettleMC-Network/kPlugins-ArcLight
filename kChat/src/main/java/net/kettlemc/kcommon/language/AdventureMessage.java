package net.kettlemc.kcommon.language;

import io.github.almightysatan.slams.Context;
import io.github.almightysatan.slams.Placeholder;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

/**
 * Minimaler Wrapper für textbasierte Messages.
 * Reicht zum Kompilieren und Anzeigen in Legacy-Form aus.
 */
public final class AdventureMessage {

    private static final LegacyComponentSerializer LEGACY_SERIALIZER = LegacyComponentSerializer.legacyAmpersand();
    private static final Context EMPTY_CONTEXT = new Context();

    private final String legacyMessage;

    private AdventureMessage(String text) {
        this.legacyMessage = text == null ? "" : text;
    }

    public static AdventureMessage of(String text) {
        return new AdventureMessage(text);
    }

    /** Gibt eine Kyori-Component zurück. */
    public Component value(Placeholder... placeholders) {
        String text = legacyMessage;
        if (placeholders != null && placeholders.length > 0) {
            for (Placeholder placeholder : placeholders) {
                if (placeholder == null) {
                    continue;
                }
                String replacement = placeholder.apply(EMPTY_CONTEXT, null);
                if (replacement == null) {
                    replacement = "";
                }
                text = text.replace('<' + placeholder.name() + '>', replacement);
            }
        }
        return LEGACY_SERIALIZER.deserialize(text);
    }
}
