package net.kettlemc.kcommon.language;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

public class AdventureUtil {
    public static String componentToLegacy(Component c) {
        return LegacyComponentSerializer.legacySection().serialize(c);
    }
}
