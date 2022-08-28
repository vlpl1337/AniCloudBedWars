package ua.darkphantom1337.anicloud.bedwars.entities.game;

import org.bukkit.Location;
import ua.darkphantom1337.anicloud.bedwars.enums.LocationType;
import ua.darkphantom1337.anicloud.bedwars.interfaces.entities.game.IGameLocation;

import java.util.HashMap;

public class GameLocation implements IGameLocation {

    private String gameID;
    private HashMap<LocationType, Location> gameLocations;

    public GameLocation(String gameID){
        this.gameID = gameID;
        this.gameLocations = new HashMap<>();
    }


    @Override
    public void addLocation(LocationType locationType, Location location) {
        this.gameLocations.put(locationType, location);
    }

    @Override
    public Location getLocation(LocationType locationType) {
        return gameLocations.get(locationType);
    }

}
