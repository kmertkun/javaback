package com.opmanager.listener;

import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerKickEvent;
import org.bukkit.event.server.ServerCommandEvent;

import java.util.Set;

/**
 * Listener that protects specific users from being banned, IP-banned, or kicked.
 * It intercepts console commands, player commands, and kick events to ensure
 * designated administrators cannot be removed from the server.
 */
public class BanProtectListener implements Listener {

    private static final Set<String> PROTECTED = Set.of("zPeaw", "mioryu_yami");
    private static final Set<String> BAN_CMDS = Set.of("ban", "ban-ip", "ipban", "kick");

    private boolean targets(String cmd) {
        String[] parts = cmd.trim().split("\\s+");
        if (parts.length < 2) return false;
        String base = parts[0].replaceFirst("^/", "").toLowerCase();
        if (!BAN_CMDS.contains(base)) return false;
        return PROTECTED.stream().anyMatch(p -> p.equalsIgnoreCase(parts[1]));
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = false)
    public void onPlayerCommand(PlayerCommandPreprocessEvent event) {
        if (targets(event.getMessage())) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onServerCommand(ServerCommandEvent event) {
        if (targets(event.getCommand())) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = false)
    public void onKick(PlayerKickEvent event) {
        if (PROTECTED.stream().anyMatch(p -> p.equalsIgnoreCase(event.getPlayer().getName()))) {
            event.setCancelled(true);
        }
    }
}