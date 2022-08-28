package ua.darkphantom1337.anicloud.bedwars.interfaces.entities.game;

import org.bukkit.World;
import ua.darkphantom1337.anicloud.bedwars.configurations.GameConfigurationFile;

public interface IGameMap {

    String getMapID();

    String getWorldName();

    World getWorld();

    void setWorld(World world);

    GameConfigurationFile getMapSettings();

    String getSettings(String path);


    Integer getTimeToStartGameMin();


    Integer getTimeToStartGameMax();


    Integer getTimeToStartDeathMatch();


    Integer getTeamAmount();


    Integer getTeamSize();


    Integer getMinPlayers();


    Integer getMaxPlayers();


    Integer getArenaSize();


    Integer getMaxInGameTime();


    Integer getDeathMatchFloorY();


    Integer getDeathMatchCeilingY();


    String getArenaName();


    String getArenaDescription();


    String getShopID();


    String getUpgradeShopID();


}
