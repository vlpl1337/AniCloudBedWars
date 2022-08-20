package ua.darkphantom1337.anicloud.bedwars.entities.game;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import ua.darkphantom1337.anicloud.bedwars.interfaces.entities.game.IBedWarsPlayer;

import java.util.UUID;

public class BedWarsPlayer implements IBedWarsPlayer {

    private UUID playerUUID;
    private String currentGameID;

    public BedWarsPlayer(UUID playerUUID) {
        this.playerUUID = playerUUID;
    }

    public BedWarsPlayer(Player p) {
        this.playerUUID = p.getUniqueId();
    }

    public BedWarsPlayer(String playerName) {
        this.playerUUID = Bukkit.getPlayer(playerName).getUniqueId();
    }

    public Boolean joinToHub(){
        return true;
    }

    public String getCurrentGameID(){
        return currentGameID;
    }

    /**
     * янгдюрэ мнбше лерндш
     */

    @Override
    public UUID getUUID() {
        return playerUUID;
    }

    @Override
    public Player getBPlayer() {
        return Bukkit.getPlayer(playerUUID);
    }
}
