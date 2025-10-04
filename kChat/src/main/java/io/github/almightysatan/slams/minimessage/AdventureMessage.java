package io.github.almightysatan.slams.minimessage;

import io.github.almightysatan.slams.Context;
import io.github.almightysatan.slams.Placeholder;
import io.github.almightysatan.slams.Slams;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

import java.util.Objects;

/**
 * Slim AdventureMessage wrapper that pulls messages from the lightweight
 * {@link Slams} implementation and deserialises them using legacy colour codes.
 */
public final class AdventureMessage {

    private static final LegacyComponentSerializer LEGACY_SERIALIZER = LegacyComponentSerializer.legacyAmpersand();
    private static final Context EMPTY_CONTEXT = new Context();

    private final Slams slams;
    private final String key;

    private AdventureMessage(String key, Slams slams) {
        this.key = key;
        this.slams = slams;
    }

    public static AdventureMessage of(String key, Slams slams) {
        Objects.requireNonNull(slams, "slams");
        return new AdventureMessage(key, slams);
    }

    private String rawMessage() {
        if (slams == null) {
            return key;
        }
        String resolved = slams.message(key);
        return resolved == null ? key : resolved;
    }

    public Component value() {
        return value((Placeholder[]) null);
    }

    public Component value(Placeholder... placeholders) {
        String raw = rawMessage();
        if (placeholders == null || placeholders.length == 0) {
            return LEGACY_SERIALIZER.deserialize(raw);
        }
        for (Placeholder placeholder : placeholders) {
            if (placeholder == null) {
                continue;
            }
            String replacement = placeholder.apply(EMPTY_CONTEXT, null);
            if (replacement == null) {
                replacement = "";
            }
            raw = raw.replace('<' + placeholder.name() + '>', replacement);
        }

        return LEGACY_SERIALIZER.deserialize(raw);
    }
}
