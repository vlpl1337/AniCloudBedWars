package ua.darkphantom1337.anicloud.bedwars.entities.team;

import org.bukkit.Location;
import ua.darkphantom1337.anicloud.bedwars.enums.BedWarsTeamColor;
import ua.darkphantom1337.anicloud.bedwars.interfaces.entities.team.ITeamBedLocation;

public class TeamBedLocation implements ITeamBedLocation {

    private BedWarsTeamColor teamColor;
    private Location bedLocation;

    public TeamBedLocation(BedWarsTeamColor teamColor, Location location) {
        this.teamColor = teamColor;
        bedLocation = location;
    }

    public void setLocation(Location location) {
        bedLocation = location;
    }

    public Boolean isTeamBed(Location loc) {
        return bedLocation.equals(loc);
    }

    public BedWarsTeamColor getTeamColor() {
        return teamColor;
    }

    public Location getLocation() {
        return bedLocation;
    }

    public String getLString(Location location) {
        return location.getWorld() + ";" + location.getBlockX() + ";" + location.getBlockY() + ";" + location.getBlockZ();
    }

}
