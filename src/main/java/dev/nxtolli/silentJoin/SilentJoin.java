package dev.nxtolli.silentJoin;

import org.bukkit.Bukkit;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

public final class SilentJoin extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {

        getLogger().info("SilentJoin initialized");

        Bukkit.getPluginManager().registerEvents(this, this);

    }

    @Override
    public void onDisable() {

        getLogger().info("SilentJoin disabled");

    }
}
