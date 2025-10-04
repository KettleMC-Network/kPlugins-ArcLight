package org.bukkit;

import java.util.UUID;

public interface World {
    String getName();

    UUID getUID();

    long getTime();

    void setTime(long time);
}
