package ua.darkphantom1337.anicloud.bedwars;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.entity.Player;
import ua.darkphantom1337.anicloud.bedwars.enums.BedWarsGameStatus;
import ua.darkphantom1337.anicloud.bedwars.interfaces.entities.game.IBedWarsGame;

public class ACBWGamePlaceholder extends PlaceholderExpansion {

    @Override
    public String getAuthor() {
        return "DarkPhantom1337";
    }

    @Override
    public String getIdentifier() {
        return "acbw";
    }

    @Override
    public String getVersion() {
        return "1.0.0";
    }

    @Override
    public String onPlaceholderRequest(Player player, String params) {
        IBedWarsGame game = AniCloudBedWars.getInstance().getGameController().getCurrentBedWarsGame();
        if (params.equals("bossbar")){
            if (AniCloudBedWars.getInstance().getGameController().getCurrentBedWarsGame() != null) {
                if (game.getGameStatus().equals(BedWarsGameStatus.WAIT_PLAYERS))
                    return "§eОжидание игроков...";
                if (game.getGameStatus().equals(BedWarsGameStatus.STARTING_WAIT_PLAYERS))
                    return "§eИгра начинается через  с.";
                if (game.getGameStatus().equals(BedWarsGameStatus.STARTING))
                    return "§eИгра начинается через "  + " с.";
            }
                return "§7Игра идёт.";
       }
       return null;
    }
}