package net.kettlemc.kessentials.listener;

import io.github.almightysatan.slams.Placeholder;
import net.kettlemc.kessentials.Essentials;
import net.kettlemc.kessentials.config.Messages;
import net.kettlemc.kessentials.util.AdventureUtil;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class JoinQuitListener implements Listener {

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        event.setJoinMessage(AdventureUtil.componentToLegacy(
                Messages.JOIN_MESSAGE.value(Placeholder.of("player", (ctx, args) -> event.getPlayer().getName()))
        ));
        // no vanish handling in shim
        Essentials.instance().homeHandler().loadHomes(event.getPlayer().getUniqueId());
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        event.setQuitMessage(AdventureUtil.componentToLegacy(
                Messages.QUIT_MESSAGE.value(Placeholder.of("player", (ctx, args) -> event.getPlayer().getName()))
        ));
        Essentials.instance().homeHandler().saveHomes(event.getPlayer().getUniqueId(), true);
    }
}
