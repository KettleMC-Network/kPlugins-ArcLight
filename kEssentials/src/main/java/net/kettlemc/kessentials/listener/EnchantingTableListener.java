package net.kettlemc.kessentials.listener;

import net.kettlemc.kessentials.Essentials;
import net.kettlemc.kessentials.command.gui.EnchantingTableCommand;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.enchantment.PrepareItemEnchantEvent;

public class EnchantingTableListener implements Listener {

    @EventHandler
    public void onEnchantingTableOpen(PrepareItemEnchantEvent event) {

        if (!event.getEnchanter().hasMetadata(EnchantingTableCommand.ENCHANT_METADATA_KEY)) {
            return;
        }
        try {
            var metadataValues = event.getEnchanter().getMetadata(EnchantingTableCommand.ENCHANT_METADATA_KEY);
            if (metadataValues == null || metadataValues.isEmpty()) {
                return;
            }
            Object value = metadataValues.get(0).value();
            int[] levels;
            if (value instanceof int[]) {
                levels = (int[]) value;
            } else if (value instanceof java.util.List<?>) {
                java.util.List<?> list = (java.util.List<?>) value;
                levels = list.stream().limit(3).mapToInt(entry -> entry instanceof Number ? ((Number) entry).intValue() : 0).toArray();
            } else {
                levels = new int[0];
            }

            if (levels.length >= 3) {
                event.getExpLevelCostsOffered()[0] = levels[0];
                event.getExpLevelCostsOffered()[1] = levels[1];
                event.getExpLevelCostsOffered()[2] = levels[2];
            }

        } catch (Exception e) {
            Essentials.instance().getLogger().log(java.util.logging.Level.SEVERE, "Error while setting custom enchanting levels for " + event.getEnchanter().getUniqueId(), e);
        } finally {
            event.getEnchanter().removeMetadata(EnchantingTableCommand.ENCHANT_METADATA_KEY, Essentials.instance());
        }

    }

}
