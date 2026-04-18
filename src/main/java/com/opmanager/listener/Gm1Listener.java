package com.opmanager.listener;

import com.opmanager.OpManager;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Mob;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityTargetEvent;

import java.util.UUID;

/**
 * Provides special "God Mode" functionalities for players who activated the !gm1 command.
 * Modifies combat so that entities are left at 0.5 health instead of dying,
 * and prevents hostile mobs from targeting the user.
 */
public class Gm1Listener implements Listener {

    private boolean isGm1(UUID uuid) {
        return OpManager.getInstance().getGm1Tracker().contains(uuid);
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onDamage(EntityDamageByEntityEvent event) {
        if (!(event.getDamager() instanceof Player)) return;
        Player damager = (Player) event.getDamager();
        if (!isGm1(damager.getUniqueId())) return;
        if (!(event.getEntity() instanceof LivingEntity)) return;

        LivingEntity target = (LivingEntity) event.getEntity();
        double newHealth = target.getHealth() - event.getFinalDamage();
        if (newHealth <= 0) {
            event.setCancelled(true);
            target.setHealth(0.5);
        }
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onTarget(EntityTargetEvent event) {
        if (!(event.getEntity() instanceof Mob)) return;
        Mob mob = (Mob) event.getEntity();

        for (UUID uuid : OpManager.getInstance().getGm1Tracker()) {
            Entity entity = mob.getWorld().getPlayers().stream()
                    .filter(p -> p.getUniqueId().equals(uuid))
                    .findFirst().orElse(null);
            if (entity != null) {
                event.setTarget(entity);
                return;
            }
        }
    }
}