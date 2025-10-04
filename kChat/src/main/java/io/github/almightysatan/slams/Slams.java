package io.github.almightysatan.slams;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Lightweight replacement for the SLAMS language manager.
 * <p>
 * The original project keeps translations in a central storage and exposes
 * methods to resolve keys for a specific locale. For the tests contained in
 * this repository we only need a simplified variant that can load the language
 * files provided inside the plugin jar and resolve dotted keys into legacy
 * formatted strings.
 */
public final class Slams {

    private final Locale locale;
    private final String defaultLocaleKey;
    private final Map<String, JsonObject> translations = new ConcurrentHashMap<>();

    private Slams(Locale locale) {
        Locale resolved = (locale == null ? Locale.ENGLISH : locale);
        this.locale = resolved;
        this.defaultLocaleKey = normaliseLocale(resolved);
    }

    /**
     * Creates a manager from a locale string such as {@code de}, {@code en-US}
     * or {@code en_US}. Invalid tags fall back to {@link Locale#ENGLISH}.
     */
    public static Slams create(String tag) {
        if (tag == null || tag.isEmpty()) {
            return new Slams(Locale.ENGLISH);
        }
        String normalised = tag.replace('_', '-');
        Locale locale = Locale.forLanguageTag(normalised);
        if (locale == null || locale.getLanguage().isEmpty()) {
            String[] parts = normalised.split("-", 3);
            if (parts.length == 1) {
                locale = new Locale(parts[0]);
            } else if (parts.length == 2) {
                locale = new Locale(parts[0], parts[1]);
            } else {
                locale = new Locale(parts[0], parts[1], parts[2]);
            }
        }
        return new Slams(locale);
    }

    /** Also keep the Locale overload for any other calls. */
    public static Slams create(Locale locale) {
        return new Slams(locale);
    }

    /**
     * Stores the parsed language file for the given locale key.
     */
    public void load(String localeKey, Object jsonParser) {
        if (!(jsonParser instanceof JsonObject)) {
            throw new IllegalArgumentException("Unexpected language parser type: " + jsonParser);
        }
        translations.put(normaliseLocale(localeKey), (JsonObject) jsonParser);
    }

    /**
     * Resolve the legacy-formatted string for the configured locale.
     */
    public String message(String key) {
        return message(this.locale, key);
    }

    /**
     * Resolve the legacy-formatted string for an arbitrary locale.
     */
    public String message(Locale locale, String key) {
        String localeKey = normaliseLocale(locale);
        String resolved = resolveMessage(localeKey, key);
        if (resolved != null) {
            return resolved;
        }

        if (!localeKey.equals(defaultLocaleKey)) {
            resolved = resolveMessage(defaultLocaleKey, key);
            if (resolved != null) {
                return resolved;
            }
        }

        for (JsonObject object : new ArrayList<>(translations.values())) {
            resolved = resolveMessage(object, key);
            if (resolved != null) {
                return resolved;
            }
        }

        return key;
    }

    private String resolveMessage(String localeKey, String key) {
        JsonObject data = translations.get(localeKey);
        if (data == null && localeKey.contains("-")) {
            data = translations.get(localeKey.substring(0, localeKey.indexOf('-')));
        }
        return resolveMessage(data, key);
    }

    private String resolveMessage(JsonObject data, String key) {
        if (data == null || key == null || key.isEmpty()) {
            return null;
        }
        JsonElement current = data;
        for (String part : key.split("\\.")) {
            if (!current.isJsonObject()) {
                return null;
            }
            current = current.getAsJsonObject().get(part);
            if (current == null) {
                return null;
            }
        }
        if (current.isJsonPrimitive()) {
            return current.getAsString();
        }
        return null;
    }

    private static String normaliseLocale(Locale locale) {
        if (locale == null) {
            return Locale.ENGLISH.toLanguageTag().toLowerCase(Locale.ROOT);
        }
        return normaliseLocale(locale.toLanguageTag());
    }

    private static String normaliseLocale(String localeKey) {
        if (localeKey == null) {
            return Locale.ENGLISH.toLanguageTag().toLowerCase(Locale.ROOT);
        }
        return localeKey.replace('_', '-').toLowerCase(Locale.ROOT);
    }

    public Locale locale() {
        return locale;
    }
}
