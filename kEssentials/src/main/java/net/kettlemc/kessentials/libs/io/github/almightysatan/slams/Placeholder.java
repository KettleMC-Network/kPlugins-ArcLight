package net.kettlemc.kessentials.libs.io.github.almightysatan.slams;

import java.util.function.BiFunction;

public class Placeholder {
    private final String name;
    private final BiFunction<Context, Object, String> fn;
    private Placeholder(String name, BiFunction<Context, Object, String> fn) {
        this.name = name; this.fn = fn;
    }
    public static Placeholder of(String name, BiFunction<Context, Object, String> fn) {
        return new Placeholder(name, fn);
    }
    public String name() { return name; }
    public String apply(Context ctx, Object arg) { return fn == null ? "" : fn.apply(ctx, arg); }
}
