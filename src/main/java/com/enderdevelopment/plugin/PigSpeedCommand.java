package com.enderdevelopment.plugin;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public final class PigSpeedCommand implements CommandExecutor {

    private final Main plugin;

    public PigSpeedCommand(Main plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        PigSpeedListener listener = plugin.getListener();
        if (args.length == 0) {
            sender.sendMessage(Component.text("Current pig speed multiplier: " + listener.getMultiplier(),
                    NamedTextColor.GOLD));
            return true;
        }
        double value;
        try {
            value = Double.parseDouble(args[0]);
        } catch (NumberFormatException e) {
            sender.sendMessage(Component.text("That is not a valid number.", NamedTextColor.RED));
            return true;
        }
        if (value < 1.0 || value > 5.0) {
            sender.sendMessage(Component.text("Multiplier must be between 1.0 and 5.0.", NamedTextColor.RED));
            return true;
        }
        listener.setMultiplier(value);
        sender.sendMessage(Component.text("Pig speed multiplier set to " + value + ".", NamedTextColor.GREEN));
        return true;
    }
}
