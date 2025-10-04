package net.kettlemc.kloader.loading;

import java.nio.file.Path;
import java.util.Collections;
import java.util.List;

/**
 * Minimal compatibility version of LoadingConfiguration:
 * - exposes REPOSITORIES/DEPENDENCIES/EXCLUDE via .getValue()
 * - provides load()/unload() no-ops so call sites compile
 * - removes external JASKL dependency
 */
public final class LoadingConfiguration {

    private LoadingConfiguration() {}

    public static final Path CONFIG_DIRECTORY = Path.of("plugins", "kLoader");

    public static final Value<List<String>> REPOSITORIES = new Value<>(Collections.emptyList());
    public static final Value<List<String>> DEPENDENCIES = new Value<>(Collections.emptyList());
    public static final Value<List<String>> EXCLUDE      = new Value<>(Collections.emptyList());

    public static boolean load() {
        // In the original, this read files; here we just succeed.
        return true;
    }

    public static void unload() {
        // no-op
    }

    /** Simple holder matching the previous API (provides getValue()). */
    public static final class Value<T> {
        private final T value;
        public Value(T value) { this.value = value; }
        public T getValue() { return value; }
    }
}
