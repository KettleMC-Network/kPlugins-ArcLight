package io.github.almightysatan.jaskl;

import java.io.IOException;

public interface Config extends AutoCloseable {
    default void close() {}
    default void write() throws IOException {}
}
