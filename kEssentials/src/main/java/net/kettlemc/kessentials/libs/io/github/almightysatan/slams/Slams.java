package net.kettlemc.kessentials.libs.io.github.almightysatan.slams;

import java.util.Locale;

public final class Slams {
    private final Locale locale;
    private Slams(Locale l) { this.locale = l == null ? Locale.ENGLISH : l; }
    public static Slams create(String tag) {
        if (tag == null || tag.isEmpty()) return new Slams(Locale.ENGLISH);
        String[] p = tag.replace('-', '_').split("_", 3);
        Locale l = p.length==1? new Locale(p[0]) : p.length==2? new Locale(p[0], p[1]) : new Locale(p[0], p[1], p[2]);
        return new Slams(l);
    }
    public static Slams create(Locale l) { return new Slams(l); }
    public Locale locale() { return locale; }
    public void load(String key, Object parser) { /* no-op */ }
}
