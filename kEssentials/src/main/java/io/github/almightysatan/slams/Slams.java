package io.github.almightysatan.slams;

import java.util.Locale;

/** Minimal stub of SLAMS with String+Locale factory methods. */
public class Slams {
    private final Locale locale;

    private Slams(Locale l) {
        this.locale = (l == null ? Locale.ENGLISH : l);
    }

    /** Original usage path: Slams.create(DEFAULT_LANGUAGE) where DEFAULT_LANGUAGE is a String. */
    public static Slams create(String tag) {
        if (tag == null || tag.isEmpty()) return new Slams(Locale.ENGLISH);
        // Accept forms like "en_US" or "en-US"
        String norm = tag.replace('_', '-');
        Locale loc = Locale.forLanguageTag(norm);
        if (loc == null || loc.getLanguage() == null || loc.getLanguage().isEmpty()) {
            // Fallback: best-effort split
            String[] parts = norm.split("-", 3);
            if (parts.length == 1)       loc = new Locale(parts[0]);
            else if (parts.length == 2)  loc = new Locale(parts[0], parts[1]);
            else                         loc = new Locale(parts[0], parts[1], parts[2]);
        }
        return new Slams(loc);
    }

    /** Also keep the Locale overload for any other calls. */
    public static Slams create(Locale l) {
        return new Slams(l);
    }

    public void load(String localeKey, Object jsonParser) { /* no-op */ }

    public Locale locale() { return locale; }
}
