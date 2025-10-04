package org.bukkit.permissions;

import org.bukkit.command.CommandSender;

public class PermissionAttachmentInfo {
    private final CommandSender sender;
    private final String permission;
    private final boolean value;

    public PermissionAttachmentInfo(CommandSender sender, String permission, boolean value) {
        this.sender = sender;
        this.permission = permission;
        this.value = value;
    }

    public CommandSender getSender() {
        return sender;
    }

    public String getPermission() {
        return permission;
    }

    public boolean getValue() {
        return value;
    }
}
