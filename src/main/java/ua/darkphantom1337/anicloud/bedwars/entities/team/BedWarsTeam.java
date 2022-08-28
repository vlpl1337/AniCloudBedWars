package ua.darkphantom1337.anicloud.bedwars.entities.team;

import ua.darkphantom1337.anicloud.bedwars.enums.BedWarsTeamColor;
import ua.darkphantom1337.anicloud.bedwars.interfaces.entities.game.IBedWarsPlayer;
import ua.darkphantom1337.anicloud.bedwars.interfaces.entities.team.IBedWarsTeam;
import ua.darkphantom1337.anicloud.bedwars.interfaces.entities.team.ITeamBedLocation;
import ua.darkphantom1337.anicloud.bedwars.interfaces.entities.team.ITeamResourceLocation;
import ua.darkphantom1337.anicloud.bedwars.interfaces.entities.team.ITeamSpawnLocation;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class BedWarsTeam implements IBedWarsTeam {

    private List<IBedWarsPlayer> teamPlayers;
    private BedWarsTeamColor teamColor;
    private Boolean isBrokenBed;

    private ITeamBedLocation teamBedLocation;
    private ITeamSpawnLocation teamSpawnLocation;
    private ITeamResourceLocation resourceLocation;

    public BedWarsTeam(BedWarsTeamColor teamColor) {
        this.teamPlayers = new ArrayList<>();
        this.teamColor = teamColor;
        this.isBrokenBed = false;
    }

    @Override
    public BedWarsTeamColor getTeamColor() {
        return teamColor;
    }

    @Override
    public List<IBedWarsPlayer> getTeamPlayers() {
        return teamPlayers;
    }

    @Override
    public void addTeamPlayer(IBedWarsPlayer player) {
        if (!teamPlayers.contains(player))
            this.teamPlayers.add(player);
    }

    @Override
    public void removeTeamPlayer(IBedWarsPlayer player) {
        this.teamPlayers.remove(player);
    }

    @Override
    public List<IBedWarsPlayer> getAliveTeamPlayers() {
        return teamPlayers.stream().filter(player -> player.isAliveInGame())
                .collect(Collectors.toList());
    }

    @Override
    public Boolean isBrokenBed() {
        return isBrokenBed;
    }

    @Override
    public void setBrokenBed(Boolean isBrokenBed) {
        this.isBrokenBed = isBrokenBed;
    }

    @Override
    public Boolean isAlive() {
        return teamPlayers.stream().filter(pl -> pl.isAliveInGame()).count() > 0;
    }

    @Override
    public void setAlive(Boolean isAlive) {
        teamPlayers.forEach(pl -> pl.setIsAliveInGame(isAlive));
    }

    @Override
    public ITeamBedLocation getBedLocation() {
        return teamBedLocation;
    }

    @Override
    public void setBedLocation(ITeamBedLocation bedLocation) {
        this.teamBedLocation = bedLocation;
    }

    @Override
    public ITeamSpawnLocation getSpawnLocations() {
        return teamSpawnLocation;
    }

    @Override
    public void setSpawnLocations(ITeamSpawnLocation teamSpawnLocations) {
        this.teamSpawnLocation = teamSpawnLocations;
    }

    @Override
    public ITeamResourceLocation getResourceLocations() {
        return resourceLocation;
    }

    @Override
    public void setResourceLocations(ITeamResourceLocation teamResourceLocation) {
        this.resourceLocation = teamResourceLocation;
    }

    @Override
    public String toString() {
        return "BWTeam/" + teamColor;
    }

}
