package ua.darkphantom1337.anicloud.bedwars.entities.game;

import me.neznamy.tab.api.TabAPI;
import me.neznamy.tab.api.scoreboard.Scoreboard;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import ua.darkphantom1337.anicloud.bedwars.AniCloudBedWars;
import ua.darkphantom1337.anicloud.bedwars.configurations.DarkYAMLFileAPI;
import ua.darkphantom1337.anicloud.bedwars.configurations.GameConfigurationFile;
import ua.darkphantom1337.anicloud.bedwars.enums.*;
import ua.darkphantom1337.anicloud.bedwars.interfaces.entities.game.IBedWarsGame;
import ua.darkphantom1337.anicloud.bedwars.interfaces.entities.game.IBedWarsPlayer;
import ua.darkphantom1337.anicloud.bedwars.interfaces.entities.game.IGameLocations;
import ua.darkphantom1337.anicloud.bedwars.interfaces.entities.game.IGameMap;
import ua.darkphantom1337.anicloud.bedwars.interfaces.entities.team.ITeamSpawnLocation;
import ua.darkphantom1337.anicloud.bedwars.messages.GameMessageModule;

import java.util.*;
import java.util.stream.Collectors;

public class BedWarsGame implements IBedWarsGame {

    private String uniqueGameID;
    private IGameMap gameMap;
    private String arenaName, arenaDescription, winnerName;
    private Integer teamAmount, teamSize, minPlayers, maxPlayers, survivingPlayersAmount,
            survivingTeamAmount, maxInGameTime, timeToDeathMatch, deathMatchFloorY,
            deathMatchCeilingY, arenaSize, allPlayersAmount, timeToStartGameMin,
            timeToStartGameMax, timeToEndGame, timeToStartGame;
    private IGameLocations gameLocations;
    private Date startedGameDate, startedDeathMatchDate, endGameDate;
    private BedWarsGameStatus gameStatus = BedWarsGameStatus.DISABLED;
    private List<String> buildersNames;
    private List<BedWarsResource> availableResources;
    private List<BedWarsTeamColor> availableTeamColors;
    private List<IBedWarsPlayer> allPlayersInGame, survivingPlayersInGame;
    private Boolean isInitializeStartMin = false,
            isInitializeStartMax = false,
            isInitializeDeathMatchStart = false,
            isInitializeEndGame = false;

    private List<String> scoreboard = new ArrayList<>();

    public BedWarsGame(String gameID) {
        if (!AniCloudBedWars.inst().getWorkType().equals(WorkType.GAME)) {
            AniCloudBedWars.inst().error("Game '" + gameID + "' cannot be started because the plugin works in mode " + AniCloudBedWars.inst().getWorkType().name());
            return;
        }
        IBedWarsGame currentGame = (IBedWarsGame) AniCloudBedWars.inst().getGameController().getCurrentBedWarsGame();
        if (currentGame == null || currentGame.getGameStatus().equals(BedWarsGameStatus.DISABLED)) {
            setGameStatus(BedWarsGameStatus.LOADING);
            new BedWarsGameSessionID("AniCloudBedWars/DarkPhantom1337");
            this.uniqueGameID = DarkYAMLFileAPI.getRandomID(16);
            /**
             * LOADING GAME DATA
             */
            AniCloudBedWars.inst().info("Loading '" + gameID + "' game...");
            if (AniCloudBedWars.inst().getGamesID().contains(gameID)) {
                /**
                 * Creating and setting up an arena.
                 */
                GameConfigurationFile gameData = AniCloudBedWars.inst().getGameData(gameID);
                setGameID(BedWarsGameSessionID.get());
                setArenaName(gameData.getGameSValue("ArenaName"));
                setArenaDescription(gameData.getGameSValue("ArenaDescription"));
                setWorldName(gameData.getGameSValue("WorldName"));
                Bukkit.getWorld(getWorldName())
                        .getEntitiesByClasses(Player.class)
                        .stream()
                        .map(p -> (Player) p)
                        .collect(Collectors.toList())
                        .forEach(p -> p.kickPlayer("§cИзвините, для создания новой игры Вы должны выйти. " +
                                "\nПодождите пару минут," +
                                "\n мы создаём для Вас новую игру"));
                setServerName(AniCloudBedWars.inst().getConfigurationsModule().getGlobalConfigurationFile().getString("ServerName"));
                setTeamAmount(gameData.getGameIValue("TeamAmount"));
                setTeamSize(gameData.getGameIValue("TeamSize"));
                setSurvivingPlayersAmount(0);
                setMaxInGameTime(gameData.getGameIValue("MaxInGameTime"));
                timeToEndGame = maxInGameTime;
                setMinPlayers(gameData.getGameIValue("MinPlayers"));
                setTimeToDeathMatch(gameData.getGameIValue("TimeToDeathMatch"));
                setDeathMatchFloorY(gameData.getGameIValue("DeathMatchFloorY"));
                setDeathMatchCeilingY(gameData.getGameIValue("DeathMatchCeilingY"));
                setArenaSize(gameData.getGameIValue("ArenaSize"));
                setAllPlayersAmount(0);
                setTimeToStartGameMin(gameData.getGameIValue("TimeToStartGameMin"));
                setTimeToStartGameMax(gameData.getGameIValue("TimeToStartGameMax"));
                timeToStartGame = timeToStartGameMin;
                setArenaWaitSpawnLoc(gameData.getGameLValue("ArenaWaitSpawnLoc"));
                setArenaCenter(gameData.getGameLValue("ArenaCenter"));
                setStartedGameDate(new Date());
                setStartedDeathMatchDate(new Date());
                setEndGameDate(new Date());
                setBuildersNames(gameData.getStringList("BuildersNames"));
                setAvailableResources(gameData.getStringList("AvailableResources").stream()
                        .map(s -> BedWarsResource.valueOf(s)).collect(Collectors.toList()));
                setSurvivingPlayersInGame(new ArrayList<Player>());
                setAllPlayersInGame(new ArrayList<Player>());
                setGameStatus(BedWarsGameStatus.LOADING_MAP);
                AniCloudBedWars.inst().info("Loading MAP for the '" + gameID + "' game...");
             setGameStatus(BedWarsGameStatus.WAIT_PLAYERS);
                updateWaitStartBoardTask();
                AniCloudBedWars.inst().getGameController().setCurrentBedWarsGame(this);
            } else {
                AniCloudBedWars.inst().error("Error on load '" + gameID + "' game.Game not configured or created.");
                return;
            }
        }
    }

    public Integer getTimeToStartGame() {
        return timeToStartGame;
    }

    public List<String> getScoreboard() {
        return scoreboard;
    }

    @Override
    public List<String> getBuilderNames() {
        return buildersNames;
    }

    @Override
    public Integer getTeamAmount() {
        return teamAmount;
    }

    @Override
    public Integer getSurvivingTeamAmount() {
        return survivingTeamAmount;
    }

    @Override
    public Integer getTeamSize() {
        return teamSize;
    }

    @Override
    public List<ITeamSpawnLocation> getTeamsSpawnLocation() {
        return null;
    }

    @Override
    public Integer getMinPlayers() {
        return minPlayers;
    }


    @Override
    public Integer getMaxPlayers() {
        return teamAmount * teamSize;
    }

    @Override
    public Integer getSurvivingPlayersAmount() {
        return survivingPlayersAmount;
    }

    @Override
    public List<IBedWarsPlayer> getAllPlayersInGame() {
        return allPlayersInGame;
    }

    @Override
    public List<IBedWarsPlayer> getSurvivingPlayers() {
        return survivingPlayersInGame;
    }

    @Override
    public List<BedWarsResource> getAvailableResources() {
        return availableResources;
    }

    @Override
    public List<BedWarsTeamColor> getAvailableTeamColors() {
        return availableTeamColors;
    }

    @Override
    public Integer getTimeToStartGameMin() {
        return timeToStartGameMin;
    }

    @Override
    public Integer getTimeToStartGameMax() {
        return timeToStartGameMax;
    }

    @Override
    public Integer getMaxInGameTime() {
        return maxInGameTime;
    }

    @Override
    public Integer getTimeToDeathMatch() {
        return timeToDeathMatch;
    }

    @Override
    public Integer getDeathMatchFloorY() {
        return deathMatchFloorY;
    }

    @Override
    public Integer getDeathMatchCeilingY() {
        return deathMatchCeilingY;
    }

    @Override
    public Integer getArenaSize() {
        return arenaSize;
    }

    @Override
    public Location getArenaCenter() {
        return null;
    }

    @Override
    public GameType getGameType() {
        return GameType.BASIC;
    }

    @Override
    public String getID() {
        return uniqueGameID;
    }

    @Override
    public IGameMap getMap() {
        return null;
    }

    @Override
    public BedWarsGameStatus getGameStatus() {
        return gameStatus;
    }

    @Override
    public OperationResult joinToGame(IBedWarsPlayer player) {
        if (player == null) {
            AniCloudBedWars.inst().error("Player not identified.");
            return OperationResult.UNSUCCESSFUL;
        }
        if (allPlayersAmount < getMaxPlayers()) {
            allPlayersAmount++;
            player.getBPlayer().teleport(gameLocations.());
            getAniCloudBedWars().info("JG4.5");
            String joinMessage = GameMessageModule.getGameJoinMessage(player.getBPlayer().getName(), getMaxPlayers() - allPlayersAmount);
            getAllPlayersInGame().forEach(gamePlayer -> gamePlayer.sendMessage(joinMessage));
            getAllPlayersInGame().add(player);
            player.getBPlayer().sendMessage(GameMessageModule.getGamePlayerJoinMessage(player.getBPlayer().getName(), getMaxPlayers() - allPlayersAmount));
            // TabAPI.getInstance().getScoreboardManager().showScoreboard(TabAPI.getInstance().getPlayer(player.getUniqueId()), getWaitStartBoard());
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

    public void updatePlayersAmount() {
        if (allPlayersAmount == getMaxPlayers()) {
            if (isInitializeStartMin && !isInitializeStartMax) {
                initializeGameStartMax();
                return;
            }
        }
        if (allPlayersAmount >= getMinPlayers()) {
            if (!isInitializeStartMin) {
                initializeGameStartMin();
                return;
            }
        }
        if (!isInitializeStartMin && !isInitializeStartMax && gameStatus.equals(BedWarsGameStatus.WAIT_PLAYERS)) {

        }
    }


    public OperationResult giveWaitStartGameItems(IBedWarsPlayer p) {
        try {
            /**
             * GIVE ITEM TO PLAYER (CHOOSE COMMAND AND ABILITIES
             */
            p.getBPlayer().getInventory().addItem(getAniCloudBedWars().getConfigurationsModule().getItemConfigurationFile().getItem("SelectTeam"));
            p.getBPlayer().getInventory().addItem(getAniCloudBedWars().getConfigurationsModule().getItemConfigurationFile().getItem("ExitGame"));
            return OperationResult.SUCCESSFULLY;
        } catch (Exception e) {

            e.printStackTrace();
            return OperationResult.PERFORMANCE_ERROR;
        }
    }

    @Override
    public OperationResult quitFromGame(IBedWarsPlayer player) {
        if (player == null) {
            AniCloudBedWars.inst().error("Player not identified.");
            return OperationResult.UNSUCCESSFUL;
        }
        if (allPlayersInGame.contains(player)) {
            if (survivingPlayersInGame.contains(player)) {
                player.getBPlayer().setHealth(0);
                survivingPlayersAmount = allPlayersAmount - 1;
                survivingPlayersInGame.remove(player);
            }
            allPlayersAmount = allPlayersAmount - 1;
            allPlayersInGame.remove(player);
            allPlayersInGame.forEach(p -> p.sendMessage("§7Игрок " + player.getBPlayer().getName() + " покинул игру."));
            return OperationResult.SUCCESSFULLY;
        }
        AniCloudBedWars.inst().error("Player " + player.getBPlayer().getName() + " is not in the game.");
        return OperationResult.PERFORMANCE_ERROR;
    }

    @Override
    public Boolean kickOfTheGame(Player player, String cause) {
        if (player == null) {
            AniCloudBedWars.inst().error("Player not identified.");
            return false;
        }
        OperationResult isQuit = quitGame(player);
        if (isQuit.equals(OperationResult.SUCCESSFULLY))
            player.kickPlayer("К сожалению Вам не разрешено играть дальше.\n"
                    + cause);
        return true;
    }

    public void updateStartGameBoard() {
        // Scoreboard scoreboard = TabAPI.getInstance().getScoreboardManager().createScoreboard("WaitStartBoard", "§eОжидаем старта",
        if (getGameStatus().equals(BedWarsGameStatus.WAIT_PLAYERS))
            scoreboard = Arrays.asList("", "§aДо старта: " + timeToStartGame.toString(),
                    "§aИгроков: §7" + allPlayersAmount + "/" + getMaxPlayers(),
                    "§aНеобходимо ещё: §7" + (minPlayers - allPlayersAmount),
                    "§aКарта: §7" + getArenaName(),
                    "§aСтатус: §7" + getGameStatus(),
                    "§aТип: §7" + getGameType().name(),
                    "§aGameID: §7" + getGameID());
        if (getGameStatus().equals(BedWarsGameStatus.STARTING_WAIT_PLAYERS))
            scoreboard = Arrays.asList("§eИгра начинается...", "§aДо старта: " + timeToStartGame.toString(),
                    "§aИгроков: §7" + allPlayersAmount + "/" + getMaxPlayers(),
                    "§aКарта: §7" + getArenaName(),
                    "§aСтатус: §7" + getGameStatus(),
                    "§aТип: §7" + getGameType().name(),
                    "§aGameID: §7" + getGameID());
        if (getGameStatus().equals(BedWarsGameStatus.STARTING))
            scoreboard = Arrays.asList("§eИгра начинается...", "§aДо старта: " + timeToStartGame.toString(),
                    "§aИгроков: §7" + allPlayersAmount + "/" + getMaxPlayers(),
                    "§aКарта: §7" + getArenaName(),
                    "§aСтатус: §7" + getGameStatus(),
                    "§aТип: §7" + getGameType().name(),
                    "§aGameID: §7" + getGameID());
        if (getGameStatus().equals(BedWarsGameStatus.IN_THE_GAME))
            scoreboard = Arrays.asList("§eВ игре",
                    "§aИгроков: §7" + allPlayersAmount + "/" + getMaxPlayers(),
                    "§aКарта: §7" + getArenaName(),
                    "§aСтатус: §7" + getGameStatus(),
                    "§aТип: §7" + getGameType().name(),
                    "§aGameID: §7" + getGameID());
        // );
    }

    public Scoreboard getWaitStartBossBar() {
        Scoreboard scoreboard = TabAPI.getInstance().getScoreboardManager().createScoreboard("WaitStartBoard", "§eОжидаем старта",

                Arrays.asList("", "§aДо старта: " + timeToStartGame.toString(),
                        "§aИгроков: " + allPlayersAmount,
                        "§aНеобходимо ещё: " + (minPlayers - allPlayersAmount),
                        "Карта: " + getGameID(),
                        "Статус: " + getGameStatus())
        );
        return scoreboard;
    }

    public void updateWaitStartBoardTask() {
        new BukkitRunnable() {
            @Override
            public void run() {
                updateStartGameBoard();
            }
        }.runTaskTimer(getAniCloudBedWars(), 20, 20);
    }

    @Override
    public Boolean hidePlayer(IBedWarsPlayer player) {
        if (player == null) {
            getAniCloudBedWars().error("Player not identified.");
            return false;
        }
        /**
         * QUIT WITHOUT KICK.
         */
        if (quitFromGame(player).equals(OperationResult.SUCCESSFULLY)) {
            player.getBPlayer().setGameMode(GameMode.SPECTATOR);
            player.getBPlayer().setFlying(true);
            player.getBPlayer().setPlayerListName("AniCloudNPC");
        }
        return false;
    }

    @Override
    public Integer getAllPlayersAmount() {
        return allPlayersAmount;
    }


    @Override
    public void setEnabled(Boolean enabled) {

    }

    @Override
    public AniCloudBedWars getAniCloudBedWars() {
        return AniCloudBedWars.inst();
    }

    @Override
    public void setGameStatus(BedWarsGameStatus gameStatus) {
        this.gameStatus = gameStatus;
    }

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
    public String getWinnerName() {
        return winnerName;
    }

    @Override
    public String getGameDataForBungee() {
        return getGameID() + getArenaName() + "";
    }

    /**
     * SET METHODS
     */

    public IBedWarsGame setGameID(String gameID) {
        this.gameID = gameID;
        return this;
    }

    public IBedWarsGame setArenaName(String arenaName) {
        this.arenaName = arenaName;
        return this;
    }

    public IBedWarsGame setArenaDescription(String arenaDescription) {
        this.arenaDescription = arenaDescription;
        return this;
    }

    public IBedWarsGame setServerName(String serverName) {
        this.serverName = serverName;
        return this;
    }

    public IBedWarsGame setWorldName(String worldName) {
        this.worldName = worldName;
        return this;
    }

    public IBedWarsGame setWinnerName(String winnerName) {
        this.winnerName = winnerName;
        return this;
    }

    public IBedWarsGame setTeamAmount(Integer teamAmount) {
        this.teamAmount = teamAmount;
        return this;
    }

    public IBedWarsGame setTeamSize(Integer teamSize) {
        this.teamSize = teamSize;
        return this;
    }

    public IBedWarsGame setMaxPlayers(Integer maxPlayers) {
        this.maxPlayers = maxPlayers;
        return this;
    }

    public void setMinPlayers(Integer minPlayers) {
        this.minPlayers = minPlayers;
    }

    public IBedWarsGame setSurvivingPlayersAmount(Integer survivingPlayersAmount) {
        this.survivingPlayersAmount = survivingPlayersAmount;
        return this;
    }

    public IBedWarsGame setMaxInGameTime(Integer maxInGameTime) {
        this.maxInGameTime = maxInGameTime;
        return this;
    }

    public IBedWarsGame setTimeToDeathMatch(Integer timeToDeathMatch) {
        this.timeToDeathMatch = timeToDeathMatch;
        return this;
    }

    public IBedWarsGame setDeathMatchFloorY(Integer deathMatchFloorY) {
        this.deathMatchFloorY = deathMatchFloorY;
        return this;
    }

    public IBedWarsGame setDeathMatchCeilingY(Integer deathMatchCeilingY) {
        this.deathMatchCeilingY = deathMatchCeilingY;
        return this;
    }

    public IBedWarsGame setArenaSize(Integer arenaSize) {
        this.arenaSize = arenaSize;
        return this;
    }

    public IBedWarsGame setAllPlayersAmount(Integer allPlayersAmount) {
        this.allPlayersAmount = allPlayersAmount;
        return this;
    }

    public IBedWarsGame setTimeToStartGameMin(Integer timeToStartGameMin) {
        this.timeToStartGameMin = timeToStartGameMin;
        return this;
    }

    public IBedWarsGame setTimeToStartGameMax(Integer timeToStartGameMax) {
        this.timeToStartGameMax = timeToStartGameMax;
        return this;
    }

    public IBedWarsGame setArenaWaitSpawnLoc(Location arenaWaitSpawnLoc) {
        this.arenaWaitSpawnLoc = arenaWaitSpawnLoc;
        return this;
    }

    public IBedWarsGame setPlayerInGameSpawnLoc(Location playerInGameSpawnLoc) {
        this.playerInGameSpawnLoc = playerInGameSpawnLoc;
        return this;
    }

    public IBedWarsGame setArenaCenter(Location arenaCenter) {
        this.arenaCenter = arenaCenter;
        return this;
    }

    public IBedWarsGame setStartedGameDate(Date startedGameDate) {
        this.startedGameDate = startedGameDate;
        return this;
    }

    public IBedWarsGame setStartedDeathMatchDate(Date startedDeathMatchDate) {
        this.startedDeathMatchDate = startedDeathMatchDate;
        return this;
    }

    public IBedWarsGame setEndGameDate(Date endGameDate) {
        this.endGameDate = endGameDate;
        return this;
    }

    public IBedWarsGame setBuildersNames(List<String> buildersNames) {
        this.buildersNames = buildersNames;
        return this;
    }

    public IBedWarsGame setAvailableResources(List<BedWarsResource> availableResources) {
        this.availableResources = availableResources;
        return this;
    }

    public IBedWarsGame setAllPlayersInGame(List<Player> allPlayersInGame) {
        this.allPlayersInGame = allPlayersInGame;
        return this;
    }

    public IBedWarsGame setSurvivingPlayersInGame(List<Player> survivingPlayersInGame) {
        this.survivingPlayersInGame = survivingPlayersInGame;
        return this;
    }

    /**
     * Main methods
     */

    public void initializeGameStartMin() {
        isInitializeStartMin = true;
        setGameStatus(BedWarsGameStatus.STARTING_WAIT_PLAYERS);
        startTimeToStartTicker();
    }

    public void initializeGameStartMax() {
        isInitializeStartMax = true;
        setGameStatus(BedWarsGameStatus.STARTING);
        if (timeToStartGame > timeToStartGameMax)
            timeToStartGame = timeToStartGameMax;
    }

    public void initializeDeathMatchStart() {
        isInitializeDeathMatchStart = true;
    }

    public void initializeEndGame() {
        isInitializeEndGame = true;
    }

    public void onGameStart() {
        startMainTimeTicker();
        allPlayersInGame.forEach(p -> p.sendMessage("§aИгра начинается..."));

    }


    /**
     * TIMERS
     */

    public void startMainBossBarUpdater() {
        /**
         * BossBar Updater
         */

    }

    public void startMainTimeTicker() {
        new BukkitRunnable() {
            @Override
            public void run() {
                if (timeToEndGame <= 0) {
                    initializeEndGame();
                    this.cancel();
                }
                if (timeToEndGame - timeToDeathMatch <= 0) {
                    initializeDeathMatchStart();
                }
                timeToEndGame--;
            }
        }.runTaskTimer(getAniCloudBedWars(), 20, 20);
    }

    public void startTimeToStartTicker() {
        new BukkitRunnable() {
            @Override
            public void run() {
                if (allPlayersAmount < minPlayers) {
                    timeToStartGame = timeToStartGameMin;
                    isInitializeStartMin = false;
                    isInitializeStartMax = false;
                    setGameStatus(BedWarsGameStatus.WAIT_PLAYERS);
                    String msg = GameMessageModule.getGameStartingCancelMessage();
                    allPlayersInGame.forEach(p -> p.sendMessage(msg));
                    this.cancel();
                }
                if (timeToStartGame <= 0) {
                    setGameStatus(BedWarsGameStatus.IN_THE_GAME);
                    onGameStart();
                    this.cancel();
                }
                if (timeToStartGame < 30) {
                    String msg = GameMessageModule.getGameStartingMessage(timeToStartGame);
                    allPlayersInGame.forEach(p -> p.sendMessage(msg));
                }
                if (timeToStartGame < 10) {
                    //String title = GameMessageModule.getGameStartingMessage(timeToStartGame);
                    allPlayersInGame.forEach(p -> p.sendTitle("§eИгра начнёться через", "§a" + timeToStartGame));
                }
                timeToStartGame--;
            }
        }.runTaskTimer(getAniCloudBedWars(), 20, 20);
    }

}
