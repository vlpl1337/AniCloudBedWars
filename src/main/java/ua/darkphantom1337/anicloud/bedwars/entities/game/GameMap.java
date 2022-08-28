package ua.darkphantom1337.anicloud.bedwars.entities.game;

import org.bukkit.World;
import ua.darkphantom1337.anicloud.bedwars.configurations.GameConfigurationFile;
import ua.darkphantom1337.anicloud.bedwars.interfaces.entities.game.IGameMap;

public class GameMap implements IGameMap {

    private String mapID;
    private World world;
    private GameConfigurationFile gameSettings;

    public GameMap(String mapID, GameConfigurationFile gameSettings) {
        this.mapID = mapID;
        this.gameSettings = gameSettings;
    }

    @Override
    public String getMapID() {
        return mapID;
    }

    @Override
    public String getWorldName() {
        return gameSettings.getGameSValue("WorldName");
    }

    @Override
    public GameConfigurationFile getMapSettings() {
        return gameSettings;
    }

    @Override
    public World getWorld() {
        return world;
    }

    @Override
    public void setWorld(World world) {
        this.world = world;
    }

    @Override
    public String getSettings(String path) {
        return getMapSettings().getGameSValue(path);
    }

    /**
     * SETTINGS FROM FILE
     */

    @Override
    public Integer getTimeToStartGameMin() {
        return getMapSettings().getGameIValue("TimeToStartGameMin");
    }

    @Override
    public Integer getTimeToStartGameMax() {
        return getMapSettings().getGameIValue("TimeToStartGameMax");
    }

    @Override
    public Integer getTimeToStartDeathMatch() {
        return getMapSettings().getGameIValue("TimeToDeathMatch");
    }

    @Override
    public Integer getTeamAmount() {
        return getMapSettings().getGameIValue("TeamAmount");
    }

    @Override
    public Integer getTeamSize() {
        return getMapSettings().getGameIValue("TeamSize");
    }

    @Override
    public Integer getMinPlayers() {
        return getMapSettings().getGameIValue("MinPlayers");
    }

    @Override
    public Integer getMaxPlayers() {
        return getTeamAmount() * getTeamSize();
    }

    @Override
    public Integer getArenaSize() {
        return getMapSettings().getGameIValue("ArenaSize");
    }

    @Override
    public Integer getMaxInGameTime() {
        return getMapSettings().getGameIValue("MaxInGameTime");
    }

    @Override
    public Integer getDeathMatchFloorY() {
        return getMapSettings().getGameIValue("DeathMatchFloorY");
    }

    @Override
    public Integer getDeathMatchCeilingY() {
        return getMapSettings().getGameIValue("DeathMatchCeilingY");
    }

    @Override
    public String getArenaName() {
        return getMapSettings().getGameSValue("ArenaName");
    }

    @Override
    public String getArenaDescription() {
        return getMapSettings().getGameSValue("ArenaDescription");
    }

    @Override
    public String getShopID() {
        return getMapSettings().getGameSValue("ShopID");
    }

    @Override
    public String getUpgradeShopID() {
        return getMapSettings().getGameSValue("UpgradeShopID");
    }

}
