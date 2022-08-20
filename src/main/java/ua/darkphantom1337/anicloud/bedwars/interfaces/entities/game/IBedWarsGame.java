package ua.darkphantom1337.anicloud.bedwars.interfaces.entities.game;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ua.darkphantom1337.anicloud.bedwars.AniCloudBedWars;
import ua.darkphantom1337.anicloud.bedwars.enums.*;
import ua.darkphantom1337.anicloud.bedwars.interfaces.entities.team.ITeamSpawnLocation;

import java.util.Date;
import java.util.HashMap;
import java.util.List;

public interface IBedWarsGame {

    /**
     * General settings
     */

    String getID();

    IGameMap getMap();

    BedWarsGameStatus getGameStatus();

    void setGameStatus(BedWarsGameStatus gameStatus);

    GameType getGameType();

    List<BedWarsResource> getAvailableResources();

    List<BedWarsTeamColor> getAvailableTeamColors();

    Integer getMinPlayers();

    Integer getMaxPlayers();

    Integer getTimeToStartGameMin();

    Integer getTimeToStartGameMax();

    Integer getMaxInGameTime();

    Integer getTimeToDeathMatch();

    Integer getDeathMatchFloorY();

    Integer getDeathMatchCeilingY();

    Integer getArenaSize();

    Location getArenaCenter();

    /**
     * Team settings
     */

    Integer getTeamAmount();

    Integer getSurvivingTeamAmount();

    Integer getTeamSize();

    List<ITeamSpawnLocation> getTeamsSpawnLocation();

    List<String> getBuilderNames();

    Integer getSurvivingPlayersAmount();

    List<IBedWarsPlayer> getAllPlayersInGame();

    List<IBedWarsPlayer> getSurvivingPlayers();

    OperationResult joinToGame(IBedWarsPlayer player);

    OperationResult quitFromGame(IBedWarsPlayer player);

    Boolean kickOfTheGame(Player player, String cause);

    Boolean hidePlayer(Player player);

    Integer getAllPlayersAmount();

    void setEnabled(Boolean enabled);

    AniCloudBedWars getAniCloudBedWars();

    Date getStartedGameDate();

    Date getStartedDeathMatchDate();

    Date getEndGameDate();

    String getWinnerName();

    String getGameDataForBungee();

}
