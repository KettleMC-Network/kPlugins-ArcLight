package net.kettlemc.klanguage.bukkit;

import net.kettlemc.klanguage.api.LanguageAPI;
import io.github.almightysatan.slams.Placeholder;
import org.bukkit.entity.Player;

public final class BukkitLanguageAPI {
    private BukkitLanguageAPI() {}
    public static LanguageAPI<Player> of() {
        return new LanguageAPI<Player>() {
            @Override
            public Placeholder[] getEntity(Player player) {
                return new Placeholder[0];
            }
        };
    }
}
