package org.bukkit.event.enchantment;

import org.bukkit.entity.Player;
import org.bukkit.event.Event;

public class PrepareItemEnchantEvent extends Event {
    private final Player enchanter;
    private final int[] expLevelCostsOffered = new int[3];

    public PrepareItemEnchantEvent(Player enchanter) {
        this.enchanter = enchanter;
    }

    public Player getEnchanter() {
        return enchanter;
    }

    public int[] getExpLevelCostsOffered() {
        return expLevelCostsOffered;
    }
}
