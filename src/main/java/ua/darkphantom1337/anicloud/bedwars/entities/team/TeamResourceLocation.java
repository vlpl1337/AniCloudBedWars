package ua.darkphantom1337.anicloud.bedwars.entities.team;

import org.bukkit.Location;
import ua.darkphantom1337.anicloud.bedwars.enums.BedWarsResource;
import ua.darkphantom1337.anicloud.bedwars.enums.BedWarsTeamColor;
import ua.darkphantom1337.anicloud.bedwars.interfaces.entities.team.ITeamResourceLocation;

import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

public class TeamResourceLocation implements ITeamResourceLocation {

    private BedWarsTeamColor bedWarsTeamColor;
    private HashMap<BedWarsResource, Location> resourceLocation;

    public TeamResourceLocation(BedWarsTeamColor teamColor){
        this.bedWarsTeamColor = teamColor;
        this.resourceLocation = new HashMap<>();
    }


    @Override
    public BedWarsTeamColor getTeamColor() {
        return bedWarsTeamColor;
    }

    @Override
    public void addLocation(BedWarsResource resource, Location location) {
        this.resourceLocation.put(resource, location);
    }

    @Override
    public Location getLocation(BedWarsResource bedWarsResource) {
        return this.resourceLocation.get(bedWarsResource);
    }

    @Override
    public Boolean isTeamResourceLocation(Location loc) {
        AtomicBoolean rs = new AtomicBoolean(false);
        this.resourceLocation.values().forEach(rl -> {
            if (loc.getBlock().equals(rl.getBlock()))
                rs.set(true);
        });
        return rs.get();
    }
}
