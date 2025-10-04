package net.kettlemc.kloader.loading;

import net.kettlemc.kloader.KLoader;
import org.bukkit.plugin.Plugin;

import java.lang.reflect.Method;
import java.util.logging.Level;

/**
 * Libby-optional loader. Compiles without Libby on the classpath and
 * uses reflection at runtime if Libby is present (either shaded or provided).
 */
public class DependencyLoader {

    // Cached Libby classes (resolved at runtime)
    private static Class<?> CLS_LIBRARY;
    private static Class<?> CLS_LIBRARY_MANAGER;
    private static Class<?> CLS_BUKKIT_LIBRARY_MANAGER;

    private static boolean resolveLibby() {
        if (CLS_LIBRARY != null) return true;
        try {
            CLS_LIBRARY = Class.forName("com.alessiodp.libby.Library");
            CLS_LIBRARY_MANAGER = Class.forName("com.alessiodp.libby.LibraryManager");
            CLS_BUKKIT_LIBRARY_MANAGER = Class.forName("com.alessiodp.libby.BukkitLibraryManager");
            return true;
        } catch (ClassNotFoundException e) {
            return false;
        }
    }

    public static void loadJaskl(Plugin plugin) {
        // keep behaviour but only if Libby is available
        if (!resolveLibby()) {
            KLoader.instance().plugin().getLogger().warning("Libby not present; skipping Jaskl dependency loading.");
            return;
        }
        try {
            Object manager = CLS_BUKKIT_LIBRARY_MANAGER.getConstructor(Plugin.class).newInstance(plugin);

            // Optional default repos (best-effort)
            invokeNoArg(manager, "addMavenCentral");
            invokeNoArg(manager, "addJCenter");
            invokeNoArg(manager, "addSonatype");

            // Load dependencies from config
            for (String spec : LoadingConfiguration.DEPENDENCIES.getValue()) {
                Object lib = buildWithVersion(spec);
                if (lib != null) {
                    CLS_LIBRARY_MANAGER.getMethod("loadLibrary", CLS_LIBRARY).invoke(manager, lib);
                }
            }
            invokeNoArg(manager, "loadLibraries");
        } catch (Throwable t) {
            KLoader.instance().plugin().getLogger().log(Level.SEVERE, "Failed to initialize Libby (reflective)", t);
        }
    }

    public static void load(Plugin plugin) {
        if (!resolveLibby()) {
            KLoader.instance().plugin().getLogger().warning("Libby not present; skipping dependency loading.");
            return;
        }
        try {
            Object manager = CLS_BUKKIT_LIBRARY_MANAGER.getConstructor(Plugin.class).newInstance(plugin);

            // Default repos
            invokeNoArg(manager, "addMavenCentral");
            invokeNoArg(manager, "addJCenter");
            invokeNoArg(manager, "addSonatype");

            // Additional repos from config
            for (String repo : LoadingConfiguration.REPOSITORIES.getValue()) {
                try {
                    CLS_LIBRARY_MANAGER.getMethod("addRepository", String.class).invoke(manager, repo);
                } catch (NoSuchMethodException ignored) { /* older libby */ }
            }

            for (String spec : LoadingConfiguration.DEPENDENCIES.getValue()) {
                Object lib = buildWithVersion(spec);
                if (lib != null) {
                    CLS_LIBRARY_MANAGER.getMethod("loadLibrary", CLS_LIBRARY).invoke(manager, lib);
                }
            }

            invokeNoArg(manager, "loadLibraries");
        } catch (Throwable t) {
            KLoader.instance().plugin().getLogger().log(Level.SEVERE, "Failed to initialize Libby (reflective)", t);
        }
    }

    private static Object buildWithVersion(String toParse) {
        try {
            String[] parts = toParse.split(":");
            if (parts.length < 3) return null;

            Object builder = CLS_LIBRARY.getMethod("builder").invoke(null);
            Method mGroupId = find(builder, "groupId", String.class);
            Method mArtifactId = find(builder, "artifactId", String.class);
            Method mVersion = find(builder, "version", String.class);

            if (mGroupId != null) mGroupId.invoke(builder, parts[0].replace(".", "{}"));
            if (mArtifactId != null) mArtifactId.invoke(builder, parts[1]);
            if (mVersion != null) mVersion.invoke(builder, parts[2]);

            // Optional flags (ignore if not in current Libby)
            Method mIsolated = find(builder, "isolatedLoad", boolean.class);
            Method mResolveTrans = find(builder, "resolveTransitiveDependencies", boolean.class);
            if (mIsolated != null) mIsolated.invoke(builder, false);
            if (mResolveTrans != null) mResolveTrans.invoke(builder, true);

            for (String exclude : LoadingConfiguration.EXCLUDE.getValue()) {
                String[] ex = exclude.split(":");
                if (ex.length >= 2) {
                    Method mEx = find(builder, "excludeTransitiveDependency", String.class, String.class);
                    if (mEx != null) mEx.invoke(builder, ex[0], ex[1]);
                }
            }

            Method mBuild = find(builder, "build");
            return (mBuild != null) ? mBuild.invoke(builder) : null;
        } catch (Throwable t) {
            System.out.println("Failed to build dependency: " + toParse + " (" + t.getClass().getSimpleName() + ")");
            return null;
        }
    }

    private static void invokeNoArg(Object target, String name) {
        try {
            Method m = target.getClass().getMethod(name);
            m.invoke(target);
        } catch (Throwable ignored) { }
    }

    private static Method find(Object target, String name, Class<?>... types) {
        try { return target.getClass().getMethod(name, types); }
        catch (NoSuchMethodException e) { return null; }
    }
}
