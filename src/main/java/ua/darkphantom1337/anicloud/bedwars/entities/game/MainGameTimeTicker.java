package ua.darkphantom1337.anicloud.bedwars.entities.game;

import org.bukkit.scheduler.BukkitRunnable;
import ua.darkphantom1337.anicloud.bedwars.AniCloudBedWars;

public class MainGameTimeTicker extends BukkitRunnable {

    private BedWarsGame game;

    public MainGameTimeTicker(BedWarsGame game) {
        this.game = game;
        this.runTaskTimer(AniCloudBedWars.inst(), 20, 20);
    }


    @Override
    public void run() {
        if (game.timeToEndGame <= 0) {
            game.initializeEndGame();
            this.cancel();
        }
        if (game.timeToEndGame - game.timeToDeathMatch <= 0) {
            game.initializeDeathMatchStart();
        }
        game.timeToEndGame--;
    }

}
