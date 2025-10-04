package net.kettlemc.kessentials.util;

import io.github.almightysatan.slams.Placeholder;
import net.kettlemc.kcommon.language.AdventureMessage;

public final class Util {
    private Util() {}

    public static String toLegacy(AdventureMessage message, Placeholder... placeholders) {
        return AdventureUtil.componentToLegacy(message.value(placeholders));
    }
}
