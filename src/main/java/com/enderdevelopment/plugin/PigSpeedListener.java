package com.enderdevelopment.plugin;

import org.bukkit.Material;
import org.bukkit.entity.Pig;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.vehicle.VehicleMoveEvent;
import org.bukkit.util.Vector;

public final class PigSpeedListener implements Listener {

    private final Main plugin;
    private double multiplier;

    public PigSpeedListener(Main plugin) {
        this.plugin = plugin;
        this.multiplier = plugin.getConfig().getDouble("speed-multiplier", 2.0);
    }

    public double getMultiplier() {
        return multiplier;
    }

    public void setMultiplier(double value) {
        this.multiplier = value;
        plugin.getConfig().set("speed-multiplier", value);
        plugin.saveConfig();
    }

    @EventHandler
    public void onVehicleMove(VehicleMoveEvent event) {
        if (!(event.getVehicle() instanceof Pig pig)) {
            return;
        }
        if (!(pig.getPassengers().stream().findFirst().orElse(null) instanceof Player driver)) {
            return;
        }
        if (!pig.hasSaddle()) {
            return;
        }
        Vector velocity = pig.getVelocity();
        double horizontal = Math.sqrt(velocity.getX() * velocity.getX() + velocity.getZ() * velocity.getZ());
        if (horizontal < 0.01) {
            return;
        }
        Vector direction = velocity.clone().setY(0).normalize();
        double boosted = Math.min(horizontal * multiplier, 1.2);
        pig.setVelocity(new Vector(direction.getX() * boosted, velocity.getY(), direction.getZ() * boosted));
    }
}
