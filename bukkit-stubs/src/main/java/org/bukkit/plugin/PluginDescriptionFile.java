package org.bukkit.plugin;

public class PluginDescriptionFile {
    private final String name;
    private final String version;
    private final String mainClass;

    public PluginDescriptionFile(String name, String version, String mainClass) {
        this.name = name;
        this.version = version;
        this.mainClass = mainClass;
    }

    public String getName() {
        return name;
    }

    public String getVersion() {
        return version;
    }

    public String getMain() {
        return mainClass;
    }
}
