package net.kettlemc.kessentials.util;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

public final class AdventureUtil {
    private AdventureUtil() {}

    public static String componentToLegacy(Component component) {
        return LegacyComponentSerializer.legacySection().serialize(component);
    }
}
