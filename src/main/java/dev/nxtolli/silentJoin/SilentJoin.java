package dev.nxtolli.silentJoin;

import org.bukkit.plugin.java.JavaPlugin;

public final class SilentJoin extends JavaPlugin {

    @Override
    public void onEnable() {

        getLogger().info("SilentJoin initialized");

    }

    @Override
    public void onDisable() {

        getLogger().info("SilentJoin disabled");

    }
}
