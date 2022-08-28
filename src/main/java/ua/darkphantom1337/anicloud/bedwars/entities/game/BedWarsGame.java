package ua.darkphantom1337.anicloud.bedwars.entities.game;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ua.darkphantom1337.anicloud.bedwars.AniCloudBedWars;
import ua.darkphantom1337.anicloud.bedwars.configurations.GameConfigurationFile;
import ua.darkphantom1337.anicloud.bedwars.controllers.GameController;
import ua.darkphantom1337.anicloud.bedwars.enums.*;
import ua.darkphantom1337.anicloud.bedwars.interfaces.entities.game.IBedWarsGame;
import ua.darkphantom1337.anicloud.bedwars.interfaces.entities.game.IBedWarsPlayer;
import ua.darkphantom1337.anicloud.bedwars.interfaces.entities.game.IGameLocation;
import ua.darkphantom1337.anicloud.bedwars.interfaces.entities.game.IGameMap;
import ua.darkphantom1337.anicloud.bedwars.interfaces.entities.team.IBedWarsTeam;
import ua.darkphantom1337.anicloud.bedwars.messages.GameMessageModule;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

public class BedWarsGame implements IBedWarsGame {

    private String gameID;

    private GameController initializer;

    private IGameMap gameMap;

    private BedWarsGameStatus gameStatus = BedWarsGameStatus.DISABLED;

    protected Integer timeToDeathMatch, timeToStartGameMin, timeToStartGameMax,
            timeToEndGame, timeToStartGame;

    private List<IBedWarsPlayer> joinedPlayers;
    private List<IBedWarsTeam> teams;

    private IGameLocation gameLocation;

    protected Boolean isInitStartMin = false, isInitStartMax = false,
            isInitDeathMatchStart = false, isInitEndGame = false;

    private Date startedGameDate, startedDeathMatchDate, endGameDate;

    public BedWarsGame(GameController initializer, IGameMap gameMap) {
        this.initializer = initializer;
        this.gameMap = gameMap;
    }

    @Override
    public void startGame(String gameStartInitiator) {
        if (!AniCloudBedWars.inst().getWorkType().equals(WorkType.GAME)) {
            AniCloudBedWars.inst().error("Game [Map=" + gameMap.getMapID() + "] cannot be started because the plugin works in mode " + AniCloudBedWars.inst().getWorkType().name());
            return;
        }
        IBedWarsGame currentGame = initializer.getCurrentBedWarsGame();
        if (currentGame == null || currentGame.getGameStatus().equals(BedWarsGameStatus.DISABLED)) {
            setGameStatus(BedWarsGameStatus.LOADING);
            new BedWarsGameSessionID("AniCloudBedWars/DarkPhantom1337");
            this.gameID = BedWarsGameSessionID.get();
            /**
             * LOADING GAME DATA
             */
            AniCloudBedWars.inst().info("Loading map " + gameMap.getMapID() + "...");
            if (AniCloudBedWars.inst().getMapsID().contains(gameMap.getMapID())) {
                /**
                 * Creating and setting up an arena.
                 */
                GameConfigurationFile gameData = gameMap.getMapSettings();
                gameMap.getWorld()
                        .getEntitiesByClasses(Player.class)
                        .stream()
                        .map(p -> (Player) p)
                        .collect(Collectors.toList())
                        .forEach(p -> p.kickPlayer("§cИзвините, для создания новой игры Вы должны выйти. " +
                                "\nПодождите пару минут," +
                                "\n мы создаём для Вас новую игру"));
                timeToEndGame = gameMap.getMaxInGameTime();
                timeToStartGame = timeToStartGameMin;
                setStartedGameDate(new Date());
                setStartedDeathMatchDate(new Date());
                setEndGameDate(new Date());
                setGameStatus(BedWarsGameStatus.LOADING_MAP);
                AniCloudBedWars.inst().info("Loading MAP for the '" + gameMap.getMapID() + "' game...");
                setGameStatus(BedWarsGameStatus.WAIT_PLAYERS);
                AniCloudBedWars.inst().getGameController().setCurrentBedWarsGame(this);
            } else {
                AniCloudBedWars.inst().error("Error on load '" + gameMap.getMapID() + "' game.Game not configured or created.");
                return;
            }
        }
    }

    /**
     * GLOBAL
     */

    @Override
    public String getGameID(){
        return gameID;
    }

    @Override
    public List<IBedWarsPlayer> getJoinedPlayers() {
        return joinedPlayers;
    }

    @Override
    public List<IBedWarsPlayer> getAllGamePlayers(Boolean isAlive) {
        List<IBedWarsPlayer> list = new ArrayList<>();
        for (IBedWarsTeam team : teams)
            list.addAll(isAlive ? team.getAliveTeamPlayers() : team.getTeamPlayers());
        return list;
    }

    @Override
    public IGameMap getGameMap() {
        return gameMap;
    }

    @Override
    public GameType getGameType() {
        return GameType.BASIC;
    }

    @Override
    public IGameLocation getGameLocation() {
        return gameLocation;
    }

    @Override
    public BedWarsGameStatus getGameStatus() {
        return gameStatus;
    }

    @Override
    public void setGameStatus(BedWarsGameStatus gameStatus) {
        this.gameStatus = gameStatus;
    }

    /**
     * Initializators
     */

    @Override
    public void initializeGameStartMin() {
        isInitStartMin = true;
        setGameStatus(BedWarsGameStatus.STARTING_WAIT_PLAYERS);
        new TimeToStartTicker(this);
    }

    @Override
    public void initializeGameStartMax() {
        isInitStartMax = true;
        setGameStatus(BedWarsGameStatus.STARTING);
        if (timeToStartGame > timeToStartGameMax)
            timeToStartGame = timeToStartGameMax;
    }

    @Override
    public void initializeDeathMatchStart() {
        isInitDeathMatchStart = true;
    }

    @Override
    public void initializeEndGame() {
        isInitEndGame = true;
    }

    /**
     * DATE
     */

    @Override
    public Date getStartedGameDate() {
        return startedGameDate;
    }

    @Override
    public Date getStartedDeathMatchDate() {
        return startedDeathMatchDate;
    }

    @Override
    public Date getEndGameDate() {
        return endGameDate;
    }

    @Override
    public void setStartedGameDate(Date startedGameDate) {
        this.startedGameDate = startedGameDate;
    }

    @Override
    public void setStartedDeathMatchDate(Date startedDeathMatchDate) {
        this.startedDeathMatchDate = startedDeathMatchDate;
    }

    @Override
    public void setEndGameDate(Date endGameDate) {
        this.endGameDate = endGameDate;
    }

    /**
     * GLOBAL  METHODS ON
     */

    @Override
    public void onGameStart() {
        new MainGameTimeTicker(this);
        getJoinedPlayers().forEach(p -> p.getBPlayer().sendMessage("§aИгра начинается..."));
    }

    @Override
    public void onDeathMatchStart() {

    }

    @Override
    public void onGameEnd() {

    }

    @Override
    public void onKill(IBedWarsPlayer killer, IBedWarsPlayer victim) {

    }

    @Override
    public void onBedBreak(IBedWarsPlayer breaker, Location bedLoc) {

    }

    /**
     * DIRECT-> METHODS
     */


    @Override
    public OperationResult quitFromGame(IBedWarsPlayer player) {
        if (player == null) {
            AniCloudBedWars.inst().error("Player not identified.");
            return OperationResult.UNSUCCESSFUL;
        }
        if (getAllGamePlayers(false).contains(player)) {
            player.setCurrentGame(null);
            player.setIsAliveInGame(false);
            getAllGamePlayers(false).forEach(p -> p.getBPlayer().sendMessage("§7Игрок " + player.getBPlayer().getName() + " покинул игру."));
            return OperationResult.SUCCESSFULLY;
        }
        kickOfTheGame(player, "Quit");
        AniCloudBedWars.inst().error("Player " + player.getBPlayer().getName() + " is not in the game.");
        return OperationResult.PERFORMANCE_ERROR;
    }

    @Override
    public Boolean kickOfTheGame(IBedWarsPlayer player, String cause) {
        if (player == null) {
            AniCloudBedWars.inst().error("Player not identified.");
            return false;
        }
        if (cause.equals("Quit"))
            player.getBPlayer().kickPlayer("Вы вышли");
        OperationResult isQuit = quitFromGame(player);
        if (isQuit.equals(OperationResult.SUCCESSFULLY))
            player.getBPlayer().kickPlayer("К сожалению Вам не разрешено играть дальше.\n"
                    + cause);
        return true;
    }

    @Override
    public OperationResult joinToGame(IBedWarsPlayer player) {
        if (player == null) {
            AniCloudBedWars.inst().error("Player not identified.");
            return OperationResult.UNSUCCESSFUL;
        }
        //TODO макс игроки добавить
        if (joinedPlayers.size() < 4) {
            player.getBPlayer().teleport(gameLocation.getLocation(LocationType.WAIT_GAME_START));
            String joinMessage = GameMessageModule.getGameJoinMessage(player.getBPlayer().getName(), 4 - joinedPlayers.size());
            joinedPlayers.forEach(gamePlayer -> gamePlayer.getBPlayer().sendMessage(joinMessage));
            joinedPlayers.add(player);
            player.getBPlayer().sendMessage(GameMessageModule.getGamePlayerJoinMessage(player.getBPlayer().getName(), 4 - joinedPlayers.size()));
            if (giveWaitStartGameItems(player).equals(OperationResult.SUCCESSFULLY)) {
                updatePlayersAmount();
                return OperationResult.SUCCESSFULLY;
            } else {
                AniCloudBedWars.inst().error("GameWaitItems not give for player " + player.getBPlayer().getName() + ". Error printed...");
                return OperationResult.PERFORMANCE_ERROR;
            }
        }
        return OperationResult.UNSUCCESSFUL;
    }

    @Override
    public void updatePlayersAmount() {
        if (joinedPlayers.size() == gameMap.getMaxPlayers()) {
            if (isInitStartMin && !isInitStartMax) {
                initializeGameStartMax();
                return;
            }
        }
        if (joinedPlayers.size() >= gameMap.getMinPlayers()) {
            if (!isInitStartMin) {
                initializeGameStartMin();
                return;
            }
        }
        if (!isInitStartMin && !isInitStartMax && getGameStatus().equals(BedWarsGameStatus.WAIT_PLAYERS)) {

        }
    }

    @Override
    public OperationResult giveWaitStartGameItems(IBedWarsPlayer p) {
        try {
            p.getBPlayer().getInventory().addItem(AniCloudBedWars.inst().getConfigurationsModule().getItemConfigurationFile().getItem("SelectTeam"));
            p.getBPlayer().getInventory().addItem(AniCloudBedWars.inst().getConfigurationsModule().getItemConfigurationFile().getItem("ExitGame"));
            return OperationResult.SUCCESSFULLY;
        } catch (Exception e) {
            e.printStackTrace();
            return OperationResult.PERFORMANCE_ERROR;
        }
    }
}
