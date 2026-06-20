package dev.nxtolli.silentJoin.Events;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class JoinQuitMessageEvent implements Listener {

    @EventHandler
    void onJoin(PlayerJoinEvent e) {

        e.joinMessage(null);
    }

    @EventHandler
    void onQuit(PlayerQuitEvent e) {

        e.quitMessage(null);
    }
}
