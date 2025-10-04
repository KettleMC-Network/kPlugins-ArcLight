package net.kettlemc.kcommon.java;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileUtil {

    /**
     * Save a classpath resource to a target path if it does not already exist.
     * Returns true on success or if the file already exists, false otherwise.
     */
    public static boolean saveResourceAsFile(Class<?> context, String resourcePath, Path target) {
        if (context == null || resourcePath == null || target == null) return false;
        try {
            if (Files.exists(target)) return true;
            Path parent = target.getParent();
            if (parent != null) Files.createDirectories(parent);
            try (InputStream in = context.getClassLoader().getResourceAsStream(resourcePath)) {
                if (in == null) return false;
                Files.copy(in, target);
                return true;
            }
        } catch (IOException e) {
            return false;
        }
    }
}
