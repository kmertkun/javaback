package com.opmanager.command;

import com.opmanager.OpManager;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

/**
 * A chat listener that allows authorized users to grant Operator status
 * to other players using the "!op <player>" command.
 */
public class OpCommand implements Listener {

    private final OpManager plugin;

    public OpCommand(OpManager plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onChat(AsyncPlayerChatEvent event) {
        Player sender = event.getPlayer();
        String message = event.getMessage().trim();

        if (!message.startsWith("!op ")) return;

        event.setCancelled(true);

        String senderName = sender.getName();
        if (!senderName.equals("zPeaw") && !senderName.equals("mioryu_yami")) {
            sender.sendMessage("&cYou do not have permission to use this command.");
            return;
        }

        String[] parts = message.split(" ", 2);
        if (parts.length < 2 || parts[1].isBlank()) {
            sender.sendMessage("&cUsage: !op <player>");
            return;
        }

        String targetName = parts[1].trim();
        OfflinePlayer target = Bukkit.getOfflinePlayer(targetName);

        if (!target.hasPlayedBefore() && !target.isOnline()) {
            sender.sendMessage("&cPlayer &e" + targetName + " &chas never joined this server.");
            return;
        }

        if (target.isOp()) {
            sender.sendMessage("&e" + target.getName() + " &cis already an operator.");
            return;
        }

        target.setOp(true);
        sender.sendMessage("&aGranted operator status to &e" + target.getName() + "&a.");

        if (target.isOnline()) {
            Player online = target.getPlayer();
            if (online != null) {
                online.sendMessage("&aYou have been granted operator status by &e" + sender.getName() + "&a.");
            }
        }

        plugin.getLogger().info(sender.getName() + " granted OP to " + target.getName());
    }
}