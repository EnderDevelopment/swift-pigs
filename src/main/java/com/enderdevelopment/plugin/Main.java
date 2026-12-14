package com.enderdevelopment.plugin;

import org.bukkit.plugin.java.JavaPlugin;

public final class Main extends JavaPlugin {

    private PigSpeedListener listener;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        this.listener = new PigSpeedListener(this);
        getServer().getPluginManager().registerEvents(listener, this);
        PigSpeedCommand command = new PigSpeedCommand(this);
        if (getCommand("pigspeed") != null) {
            getCommand("pigspeed").setExecutor(command);
        }
        getLogger().info("FastPigs enabled! Speed multiplier: " + listener.getMultiplier());
    }

    public PigSpeedListener getListener() {
        return listener;
    }

    @Override
    public void onDisable() {
        getLogger().info("FastPigs disabled.");
    }
}
