package ua.darkphantom1337.anicloud.bedwars.interfaces.entities.game;

import org.bukkit.entity.Player;

import java.util.UUID;

public interface IBedWarsPlayer {

    UUID getUUID();

    Player getBPlayer();

    Boolean inGame();

    Boolean isAliveInGame();

    void setIsAliveInGame(Boolean isAliveInGame);

    IBedWarsGame getCurrentGame();

    void setCurrentGame(IBedWarsGame game);

}










