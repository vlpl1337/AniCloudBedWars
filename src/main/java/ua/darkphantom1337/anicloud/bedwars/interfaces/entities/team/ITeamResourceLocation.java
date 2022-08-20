package ua.darkphantom1337.anicloud.bedwars.interfaces.entities.team;

import org.bukkit.Location;
import ua.darkphantom1337.anicloud.bedwars.enums.BedWarsResource;
import ua.darkphantom1337.anicloud.bedwars.enums.BedWarsTeamColor;
import ua.darkphantom1337.anicloud.bedwars.enums.LocationType;

public interface ITeamResourceLocation {

    BedWarsTeamColor getTeamColor();

    void addLocation(BedWarsResource resource, Location location);

    Location getLocation(LocationType locationType);

    Boolean isTeamResourceLocation(Location loc);

}
