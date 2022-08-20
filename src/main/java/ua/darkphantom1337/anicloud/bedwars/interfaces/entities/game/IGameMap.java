package ua.darkphantom1337.anicloud.bedwars.interfaces.entities.game;

import org.bukkit.World;

public interface IGameMap {

    String getWorldName();

    World getWorld();

    void setWorld(World world);

    void setWorldName(String name);
}
