package org.bukkit.util;

import java.util.Collection;

public final class StringUtil {
    private StringUtil() {}

    public static <T extends Collection<? super String>> T copyPartialMatches(String token, Iterable<String> originals, T collection) {
        if (token == null) {
            token = "";
        }
        if (originals == null) {
            return collection;
        }
        for (String original : originals) {
            if (original == null) {
                continue;
            }
            if (startsWithIgnoreCase(original, token)) {
                collection.add(original);
            }
        }
        return collection;
    }

    private static boolean startsWithIgnoreCase(String string, String prefix) {
        if (prefix == null || prefix.isEmpty()) {
            return true;
        }
        if (string == null) {
            return false;
        }
        if (prefix.length() > string.length()) {
            return false;
        }
        return string.regionMatches(true, 0, prefix, 0, prefix.length());
    }
}
