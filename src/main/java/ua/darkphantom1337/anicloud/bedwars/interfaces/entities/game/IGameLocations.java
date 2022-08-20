package ua.darkphantom1337.anicloud.bedwars.interfaces.entities.game;

import ua.darkphantom1337.anicloud.bedwars.enums.LocationType;
import ua.darkphantom1337.anicloud.bedwars.interfaces.entities.team.ITeamBedLocation;

public interface IGameLocations {

    LocationType getType();

    void setTeamColor();

    ITeamBedLocation getBedLocation();

    void setBedLocation(ITeamBedLocation bedLocation);
}
