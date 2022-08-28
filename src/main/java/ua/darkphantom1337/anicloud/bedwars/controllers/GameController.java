package ua.darkphantom1337.anicloud.bedwars.controllers;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.scheduler.BukkitRunnable;
import ua.darkphantom1337.anicloud.bedwars.AniCloudBedWars;
import ua.darkphantom1337.anicloud.bedwars.configurations.GameConfigurationFile;
import ua.darkphantom1337.anicloud.bedwars.entities.game.BedWarsGame;
import ua.darkphantom1337.anicloud.bedwars.entities.game.BedWarsGameSessionID;
import ua.darkphantom1337.anicloud.bedwars.entities.game.BedWarsPlayer;
import ua.darkphantom1337.anicloud.bedwars.entities.game.GameMap;
import ua.darkphantom1337.anicloud.bedwars.enums.BedWarsGameStatus;
import ua.darkphantom1337.anicloud.bedwars.enums.OperationResult;
import ua.darkphantom1337.anicloud.bedwars.enums.WorkType;
import ua.darkphantom1337.anicloud.bedwars.interfaces.entities.game.IBedWarsGame;
import ua.darkphantom1337.anicloud.bedwars.interfaces.entities.game.IBedWarsPlayer;

import java.util.HashMap;
import java.util.Random;

public class GameController implements Listener {

    private AniCloudBedWars aniCloudBedWars;
    private static GameController gameController;
    private HashMap<String, IBedWarsGame> availableGames = new HashMap<>();
    private Boolean isEnabled = false;
    private IBedWarsGame currentBedWarsGame;
    private static HashMap<String, GameConfigurationFile> gameConfigurationFileHashMap = new HashMap<>();

    public GameController(AniCloudBedWars aniCloudBedWars) {
        try {
            this.aniCloudBedWars = aniCloudBedWars;
            getAniCloudBedWars().info("Loading 'GameController' ...");
            gameController = this;
            initializeGameController();
        } catch (Exception e) {
            AniCloudBedWars.inst().error("Error in loading game controller. Error:");
            e.printStackTrace();
        }
    }

    public GameController setCurrentBedWarsGame(IBedWarsGame currentBedWarsGame) {
        this.currentBedWarsGame = currentBedWarsGame;
        return this;
    }

    public AniCloudBedWars getAniCloudBedWars() {
        return aniCloudBedWars;
    }

    public static GameController getGameController() {
        return gameController;
    }

    public HashMap<String, IBedWarsGame> getAvailableGames() {
        return availableGames;
    }

    public void initializeGameController() {
        try {
            getAniCloudBedWars().info("Initializing game controller...");
            Bukkit.getPluginManager().registerEvents(this, aniCloudBedWars);
            isEnabled = true;
        } catch (Exception e) {
            AniCloudBedWars.inst().error("Error in initializing game controller. Error:");
            e.printStackTrace();
        }
    }

    @EventHandler
    public void onJoinToBedWarsGame(PlayerJoinEvent e) {
        Player p = e.getPlayer();
        IBedWarsPlayer bwPlayer = new BedWarsPlayer(p.getUniqueId());
        IBedWarsPlayer bedWarsPlayer = new BedWarsPlayer(p.getUniqueId());
        if (aniCloudBedWars.getWorkType().equals(WorkType.CREATING)) {
            if (p.isOp()) {
                p.sendMessage(aniCloudBedWars.getInGamePrefix() + "§e-> Вы в режиме создания/редактирования игр. \n/acbw editHelp - для помощи.");
            } else {
                p.kickPlayer("Game not started, please wait." + "\nby DarkPhantom1337.");
            }
            return;
        }
        if (getCurrentBedWarsGame() != null
                && getCurrentBedWarsGame().getGameStatus()
                .equals(BedWarsGameStatus.WAIT_PLAYERS)) {
            if (getCurrentBedWarsGame().joinToGame(bwPlayer).equals(OperationResult.SUCCESSFULLY)) {
                aniCloudBedWars.info("Player " + p.getName() + " join to game. Game: " + getCurrentBedWarsGame().getGameID());
            } else {
                p.kickPlayer("GameFULL"
                        + "\nby DarkPhantom1337.");
            }
        } else {
            aniCloudBedWars.error("Game not started, please wait."
                    + "LastSessionId: " + BedWarsGameSessionID.get()
                    + "Nick: " + p.getName()
                    + "\nby DarkPhantom1337.");
            p.kickPlayer("Game not started, please wait."
                    + "LastSessionId: " + BedWarsGameSessionID.get()
                    + "\nby DarkPhantom1337.");
            new BukkitRunnable() {
                @Override
                public void run() {
                    if (AniCloudBedWars.inst().getGameController().getCurrentBedWarsGame() != null
                            && AniCloudBedWars.inst().getGameController().getCurrentBedWarsGame().getGameStatus()
                            .equals(BedWarsGameStatus.DISABLED)) {
                        AniCloudBedWars.inst().getGameController()
                                .startAniCloudBedWarsGame(AniCloudBedWars.inst().getMapsID()
                                        .get(new Random()
                                                .nextInt(AniCloudBedWars.inst()
                                                        .getMapsID().size() - 1)));
                    } else
                        this.cancel();
                }
            }.runTaskLater(aniCloudBedWars, 20 * 60);
        }
    }

    public Boolean isEnabled() {
        return isEnabled;
    }

    public IBedWarsGame getCurrentBedWarsGame() {
        return currentBedWarsGame;
    }

    public String getCurrentGameSessionID() {
        return BedWarsGameSessionID.get();
    }

    public OperationResult startAniCloudBedWarsGame(String gameID) {
        try {
            IBedWarsGame bedWarsGame = new BedWarsGame(this,new GameMap(gameID, getGameConfigurationFile(gameID)));
            return OperationResult.SUCCESSFULLY.setDescription("Game '" + BedWarsGameSessionID.get() + "' started.");
        } catch (Exception e) {
            aniCloudBedWars.error("Error in start bed wars game.");
            e.printStackTrace();
            return OperationResult.UNSUCCESSFUL;
        }
    }

    public GameConfigurationFile getGameConfigurationFile(String gameID) {
        if (gameConfigurationFileHashMap.containsKey(gameID))
            return gameConfigurationFileHashMap.get(gameID);
        return new GameConfigurationFile(aniCloudBedWars, gameID);
    }
}
