package org.bukkit.command;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Command {
    private final String name;
    private String permission;
    private final List<String> aliases = new ArrayList<>();

    public Command(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public String getPermission() {
        return permission;
    }

    public void setPermission(String permission) {
        this.permission = permission;
    }

    public List<String> getAliases() {
        return Collections.unmodifiableList(aliases);
    }
}
