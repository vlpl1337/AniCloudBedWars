package ua.darkphantom1337.anicloud.bedwars.entities.team;

import org.bukkit.Location;
import ua.darkphantom1337.anicloud.bedwars.enums.BedWarsTeamColor;
import ua.darkphantom1337.anicloud.bedwars.enums.LocationType;
import ua.darkphantom1337.anicloud.bedwars.interfaces.entities.team.ITeamSpawnLocation;

import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

public class TeamSpawnLocation implements ITeamSpawnLocation {

    private BedWarsTeamColor bedWarsTeamColor;
    private HashMap<LocationType, Location> spawnLocation;

    public TeamSpawnLocation(BedWarsTeamColor teamColor) {
        this.bedWarsTeamColor = teamColor;
        this.spawnLocation = new HashMap<>();
    }

    @Override
    public BedWarsTeamColor getTeamColor() {
        return bedWarsTeamColor;
    }

    @Override
    public void addLocation(LocationType locationType, Location location) {
        spawnLocation.put(locationType, location);
    }

    @Override
    public Location getLocation(LocationType locationType) {
        return spawnLocation.get(locationType);
    }

    @Override
    public Boolean isTeamSpawnLocation(Location loc) {
        AtomicBoolean rs = new AtomicBoolean(false);
        this.spawnLocation.values().forEach(rl -> {
            if (loc.getBlock().equals(rl.getBlock()))
                rs.set(true);
        });
        return rs.get();
    }

}
