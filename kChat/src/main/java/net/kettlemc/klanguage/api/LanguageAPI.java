package net.kettlemc.klanguage.api;

import io.github.almightysatan.slams.Placeholder;
import org.bukkit.entity.Player;

public interface LanguageAPI<T> {
    Placeholder[] getEntity(Player player);
}
