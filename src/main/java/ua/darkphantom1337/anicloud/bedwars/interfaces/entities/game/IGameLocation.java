package ua.darkphantom1337.anicloud.bedwars.interfaces.entities.game;

import org.bukkit.Location;
import ua.darkphantom1337.anicloud.bedwars.enums.LocationType;


public interface IGameLocation {

    void addLocation(LocationType locationType, Location location);

    Location getLocation(LocationType locationType);

}
