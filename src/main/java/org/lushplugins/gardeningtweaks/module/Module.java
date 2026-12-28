package org.lushplugins.gardeningtweaks.module;

import org.bukkit.Bukkit;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.lushplugins.gardeningtweaks.GardeningTweaks;

public class Module {
    private boolean enabled = false;

    public void onEnable() {}

    public void enable() {
        if (enabled) {
            return;
        }

        onEnable();

        if (this instanceof Listener listener) {
            Bukkit.getPluginManager().registerEvents(
                listener, GardeningTweaks.getInstance()
            );
        }

        enabled = true;
        GardeningTweaks.getInstance().getLogger().info(
            "Enabled module: " + getClass().getSimpleName()
        );
    }

    public void onDisable() {}

    public void disable() {
        if (!enabled) {
            return;
        }

        if (this instanceof Listener listener) {
            HandlerList.unregisterAll(listener);
        }

        enabled = false;
        onDisable();
    }

    public void reload() {
        disable();
        enable();
    }
}
