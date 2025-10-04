package org.bukkit;

import java.util.UUID;

/**
 * Very small world implementation that keeps track of time and identifiers.
 * Useful for unit tests that rely on player locations (e.g. /home or /warp).
 */
public class SimpleWorld implements World {

    private final UUID uid;
    private final String name;
    private long time;

    public SimpleWorld(String name) {
        this(name, UUID.randomUUID());
    }

    public SimpleWorld(String name, UUID uid) {
        this.name = name;
        this.uid = uid != null ? uid : UUID.randomUUID();
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public UUID getUID() {
        return uid;
    }

    @Override
    public long getTime() {
        return time;
    }

    @Override
    public void setTime(long time) {
        this.time = time;
    }
}
