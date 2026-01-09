package dev.renso.arrowfix;

import org.bukkit.entity.Arrow;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.ProjectileHitEvent;

public class ArrowListener implements Listener {

    private final ArrowFix plugin;

    public ArrowListener(ArrowFix plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onProjectileHit(ProjectileHitEvent event) {
        Projectile projectile = event.getEntity();
        if (projectile instanceof Arrow) {
            // Eliminar la flecha al impactar para evitar acumulación.
            projectile.remove();
        }
    }
}
