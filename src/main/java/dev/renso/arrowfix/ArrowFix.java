package dev.renso.arrowfix;

import org.bukkit.plugin.java.JavaPlugin;

public class ArrowFix extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("ArrowFix v" + getDescription().getVersion() + " enabled.");
        getServer().getPluginManager().registerEvents(new ArrowListener(this), this);
    }

    @Override
    public void onDisable() {
        getLogger().info("ArrowFix disabled.");
    }
}
