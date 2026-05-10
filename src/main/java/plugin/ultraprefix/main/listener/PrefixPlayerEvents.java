package plugin.ultraprefix.main.listener;

import plugin.ultraprefix.main.dataplayer.*;
import org.bukkit.event.*;
import org.bukkit.event.player.*;

public class PrefixPlayerEvents implements Listener
{
    @EventHandler
    public void onJoin(final PlayerJoinEvent ev) {
        final PrefixPlayer player = new PrefixPlayer(ev.getPlayer().getName());
        player.load(ev.getPlayer().getName());
    }
    
    @EventHandler
    public void onQuit(final PlayerQuitEvent ev) {
        if (PrefixPlayer.players.containsKey(ev.getPlayer().getName())) {
            final PrefixPlayer player = PrefixPlayer.getPrefixPlayer(ev.getPlayer().getName());
            player.unload(ev.getPlayer().getName());
        }
    }
}
