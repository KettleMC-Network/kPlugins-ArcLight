package net.kettlemc.kcommon.language;

import io.github.almightysatan.slams.Context;
import io.github.almightysatan.slams.Placeholder;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;

/**
 * AdventureMessage-Wrapper, der auf der alten API basiert und MiniMessage-Strings
 * inklusive SLAMS-Placeholders auswertet. Damit werden Layouts mit Farben und
 * Emojis wieder korrekt wiedergegeben.
 */
public final class AdventureMessage {

    private static final MiniMessage MINI_MESSAGE = MiniMessage.miniMessage();

    private final String miniMessage;

    private AdventureMessage(String miniMessage) {
        this.miniMessage = miniMessage == null ? "" : miniMessage;
    }

    public static AdventureMessage of(String miniMessage) {
        return new AdventureMessage(miniMessage);
    }

    public Component value() {
        return MINI_MESSAGE.deserialize(miniMessage);
    }

    public Component value(Placeholder... placeholders) {
        return MINI_MESSAGE.deserialize(miniMessage, buildResolver(placeholders));
    }

    private static TagResolver buildResolver(Placeholder[] placeholders) {
        if (placeholders == null || placeholders.length == 0) {
            return TagResolver.empty();
        }

        TagResolver.Builder builder = TagResolver.builder();
        Context context = new Context();
        for (Placeholder placeholder : placeholders) {
            if (placeholder == null) {
                continue;
            }
            String name = placeholder.name();
            if (name == null || name.isBlank()) {
                continue;
            }
            String replacement = placeholder.apply(context, null);
            builder.resolver(net.kyori.adventure.text.minimessage.tag.resolver.Placeholder.unparsed(name, replacement == null ? "" : replacement));
        }
        return builder.build();
    }

    @Override
    public String toString() {
        return miniMessage;
    }
}
