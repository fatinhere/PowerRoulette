
package me.powerroulette;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;

public final class PowerRoulette extends JavaPlugin {

    private boolean smpStarted;

    @Override
    public void onEnable() {
        saveDefaultConfig();

        smpStarted = getConfig().getBoolean(
            "smp-started", false
        );

        getLogger().info("PowerRoulette enabled!");

        if (smpStarted) {
            getLogger().info("Power SMP is ACTIVE!");
        } else {
            getLogger().info("Power SMP is INACTIVE.");
        }
    }

    @Override
    public boolean onCommand(
        CommandSender sender,
        Command command,
        String label,
        String[] args
    ) {
        if (!command.getName().equalsIgnoreCase("startsmp")) {
            return false;
        }

        if (!sender.hasPermission("powerroulette.admin")) {
            sender.sendMessage("§cYou don't have permission!");
            return true;
        }

        if (args.length != 1 ||
            !args[0].equalsIgnoreCase("power")) {
            sender.sendMessage("§cUsage: /startsmp power");
            return true;
        }

        if (smpStarted) {
            sender.sendMessage("§cPower SMP is already active!");
            return true;
        }

        smpStarted = true;

        getConfig().set("smp-started", true);
        saveConfig();

        sender.sendMessage("§6§lPOWER SMP ACTIVATED!");

        getServer().broadcastMessage(
            "§6§lPOWER SMP HAS STARTED!"
        );

        return true;
    }

    public boolean isSmpStarted() {
        return smpStarted;
    }
}
