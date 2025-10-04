package io.github.almightysatan.slams.parser;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;

/**
 * Minimal JSON helper that mimics the behaviour of the real SLAMS parser.
 * <p>
 * The production library exposes a Jackson based parser. For the purposes of
 * this stripped down development environment we only need to return the parsed
 * language file as a {@link JsonObject}. GSON is light-weight and already used
 * in other modules, so we reuse it here to keep the stub tiny while still
 * functional.
 */
public final class JacksonParser {

    private JacksonParser() {
    }

    public static JsonObject createJsonParser(File file) {
        try (Reader reader = new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8)) {
            JsonElement element = JsonParser.parseReader(reader);
            if (!element.isJsonObject()) {
                throw new IllegalArgumentException("Language file does not contain a JSON object: " + file.getAbsolutePath());
            }
            return element.getAsJsonObject();
        } catch (IOException ex) {
            throw new UncheckedIOException("Failed to read language file: " + file.getAbsolutePath(), ex);
        }
    }
}
