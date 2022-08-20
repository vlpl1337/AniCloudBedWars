package ua.darkphantom1337.anicloud.bedwars.interfaces.entities.team;

import org.bukkit.Location;
import ua.darkphantom1337.anicloud.bedwars.enums.BedWarsTeamColor;
import ua.darkphantom1337.anicloud.bedwars.enums.LocationType;

public interface ITeamSpawnLocation {

    BedWarsTeamColor getTeamColor();

    void addLocation(LocationType locationType, Location location);

    Location getLocation(LocationType locationType);

    Boolean isTeamSpawnLocation(Location loc);

}
