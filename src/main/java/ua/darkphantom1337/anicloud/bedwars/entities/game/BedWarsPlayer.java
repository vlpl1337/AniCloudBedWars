package ua.darkphantom1337.anicloud.bedwars.entities.game;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import ua.darkphantom1337.anicloud.bedwars.interfaces.entities.game.IBedWarsGame;
import ua.darkphantom1337.anicloud.bedwars.interfaces.entities.game.IBedWarsPlayer;

import java.util.UUID;

public class BedWarsPlayer implements IBedWarsPlayer {

    private UUID playerUUID;
    private String currentGameID;
    private Boolean isAliveInGame;
    private Boolean inGame;

    private IBedWarsGame currentGame;

    public BedWarsPlayer(UUID uuid) {
        this.playerUUID = uuid;
        this.currentGameID = "";
        this.inGame = false;
        this.isAliveInGame = false;
    }

    @Override
    public UUID getUUID() {
        return playerUUID;
    }

    @Override
    public Player getBPlayer() {
        return Bukkit.getPlayer(playerUUID);
    }

    @Override
    public Boolean inGame() {
        return currentGame == null ? false : currentGame.getAllGamePlayers(false).contains(this);
    }

    @Override
    public Boolean isAliveInGame() {
        return isAliveInGame;
    }

    @Override
    public void setIsAliveInGame(Boolean isAliveInGame) {
        this.isAliveInGame = isAliveInGame;
    }

    @Override
    public IBedWarsGame getCurrentGame() {
        return currentGame;
    }

    @Override
    public void setCurrentGame(IBedWarsGame game) {
        this.currentGame = game;
    }

    @Override
    public String toString() {
        return "BWPlayer/" + playerUUID;
    }

}
