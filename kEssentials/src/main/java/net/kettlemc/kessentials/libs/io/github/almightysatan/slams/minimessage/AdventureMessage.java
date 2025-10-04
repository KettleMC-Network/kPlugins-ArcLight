package net.kettlemc.kessentials.libs.io.github.almightysatan.slams.minimessage;

import net.kettlemc.kessentials.libs.io.github.almightysatan.slams.Placeholder;
import net.kyori.adventure.text.Component;

public class AdventureMessage {
    private final String key;
    public AdventureMessage(String key) { this.key = key; }
    public static AdventureMessage of(String key, Object slams) { return new AdventureMessage(key); }
    public Component value(Placeholder... placeholders) { return Component.text(key); }
}
