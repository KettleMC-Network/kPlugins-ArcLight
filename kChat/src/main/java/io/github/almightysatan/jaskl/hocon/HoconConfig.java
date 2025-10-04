package io.github.almightysatan.jaskl.hocon;

import io.github.almightysatan.jaskl.Config;
import java.io.File;

public final class HoconConfig {
    private HoconConfig() {}
    public static Config of(File file, String description) {
        return new Config() {}; // no-op config
    }
}
