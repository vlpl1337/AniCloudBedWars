package ua.darkphantom1337.anicloud.bedwars.interfaces.entities.team;

import org.bukkit.Location;
import ua.darkphantom1337.anicloud.bedwars.enums.BedWarsTeamColor;

public interface ITeamBedLocation {

    void setLocation(Location location);

    Boolean isTeamBed(Location loc);

    BedWarsTeamColor getTeamColor();

    Location getLocation();

    String getLString(Location location);

}
