package ua.darkphantom1337.anicloud.bedwars.entities.game;

import org.bukkit.scheduler.BukkitRunnable;
import ua.darkphantom1337.anicloud.bedwars.AniCloudBedWars;
import ua.darkphantom1337.anicloud.bedwars.enums.BedWarsGameStatus;
import ua.darkphantom1337.anicloud.bedwars.messages.GameMessageModule;

public class TimeToStartTicker extends BukkitRunnable {

    private BedWarsGame game;

    public TimeToStartTicker(BedWarsGame game) {
        this.game = game;
        this.runTaskTimer(AniCloudBedWars.inst(), 20, 20);
    }

    @Override
    public void run() {
        if (game.getJoinedPlayers().size() < game.getGameMap().getMinPlayers()) {
            game.timeToStartGame = game.timeToStartGameMin;
            game.isInitStartMin = false;
            game.isInitStartMax = false;
            game.setGameStatus(BedWarsGameStatus.WAIT_PLAYERS);
            String msg = GameMessageModule.getGameStartingCancelMessage();
            game.getJoinedPlayers().forEach(p -> p.getBPlayer().sendMessage(msg));
            this.cancel();
        }
        if (game.timeToStartGame <= 0) {
            game.setGameStatus(BedWarsGameStatus.IN_THE_GAME);
            game.onGameStart();
            this.cancel();
        }
        if (game.timeToStartGame < 30) {
            String msg = GameMessageModule.getGameStartingMessage(game.timeToStartGame);
            game.getJoinedPlayers().forEach(p -> p.getBPlayer().sendMessage(msg));
        }
        if (game.timeToStartGame < 10) {
            game.getJoinedPlayers().forEach(p -> p.getBPlayer().sendTitle("§eИгра начнёться через", "§a" + game.timeToStartGame));
        }
        game.timeToStartGame--;
    }
}

