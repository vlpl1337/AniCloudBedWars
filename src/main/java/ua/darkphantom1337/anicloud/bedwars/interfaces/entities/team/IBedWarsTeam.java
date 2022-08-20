package ua.darkphantom1337.anicloud.bedwars.interfaces.entities.team;

import ua.darkphantom1337.anicloud.bedwars.enums.BedWarsTeamColor;
import ua.darkphantom1337.anicloud.bedwars.interfaces.entities.game.IBedWarsPlayer;

import java.util.List;

public interface IBedWarsTeam {

    BedWarsTeamColor getTeamColor();

    void setTeamColor();

    List<IBedWarsPlayer> getTeamPlayers();

    void addTeamPlayer(IBedWarsPlayer player);

    void removeTeamPlayer(IBedWarsPlayer player);

    List<IBedWarsPlayer> getAliveTeamPlayers();

    void addAliveTeamPlayer(IBedWarsPlayer player);

    void removeAliveTeamPlayer(IBedWarsPlayer player);

    Boolean isBrokenBed();

    void setBrokenBed(Boolean isBrokenBed);

    Boolean isAlive();

    void setAlive(Boolean isAlive);

    ITeamBedLocation getBedLocation();

    void setBedLocation(ITeamBedLocation bedLocation);

    ITeamSpawnLocation getSpawnLocations();

    void setSpawnLocations(ITeamSpawnLocation teamSpawnLocations);

    ITeamResourceLocation getResourceLocations();

    void setResourceLocations(ITeamResourceLocation teamResourceLocation);

}
