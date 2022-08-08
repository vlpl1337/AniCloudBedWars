package ua.darkphantom1337.anicloud.bedwars.interfaces.menu;

import org.bukkit.Bukkit;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

public interface IEventListener extends Listener {

    default void register(Plugin plugin) {
        Bukkit.getPluginManager().registerEvents(this, plugin);
    }

}
