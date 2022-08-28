package ua.darkphantom1337.anicloud.bedwars.entities.team;

import org.bukkit.Location;
import ua.darkphantom1337.anicloud.bedwars.enums.BedWarsTeamColor;
import ua.darkphantom1337.anicloud.bedwars.interfaces.entities.team.ITeamBedLocation;

public class TeamBedLocation implements ITeamBedLocation {

    private BedWarsTeamColor teamColor;
    private Location bedLocation;

    public TeamBedLocation(BedWarsTeamColor teamColor, Location location) {
        this.teamColor = teamColor;
        this.bedLocation = location;
    }

    @Override
    public void setLocation(Location location) {
        bedLocation = location;
    }

    @Override
    public Boolean isTeamBed(Location loc) {
        return bedLocation.equals(loc);
    }

    @Override
    public BedWarsTeamColor getTeamColor() {
        return teamColor;
    }

    @Override
    public Location getLocation() {
        return bedLocation;
    }

    @Override
    public String getLString(Location location) {
        return location.getWorld() + ";" + location.getBlockX() + ";" + location.getBlockY() + ";" + location.getBlockZ();
    }

}
