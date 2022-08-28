package ua.darkphantom1337.anicloud.bedwars.interfaces.entities.game;

import org.bukkit.Location;
import ua.darkphantom1337.anicloud.bedwars.enums.BedWarsGameStatus;
import ua.darkphantom1337.anicloud.bedwars.enums.GameType;
import ua.darkphantom1337.anicloud.bedwars.enums.OperationResult;

import java.util.Date;
import java.util.List;

public interface IBedWarsGame {

    void startGame(String gameStartInitiator);

    String getGameID();

    List<IBedWarsPlayer> getJoinedPlayers();

    List<IBedWarsPlayer> getAllGamePlayers(Boolean isAlive);

    IGameMap getGameMap();

    GameType getGameType();

    IGameLocation getGameLocation();

    BedWarsGameStatus getGameStatus();

    void setGameStatus(BedWarsGameStatus gameStatus);

    void initializeGameStartMin();

    void initializeGameStartMax();

    void initializeDeathMatchStart();

    void initializeEndGame();

    Date getStartedGameDate();

    Date getStartedDeathMatchDate();

    Date getEndGameDate();

    void setStartedGameDate(Date startedGameDate);

    void setStartedDeathMatchDate(Date startedDeathMatchDate);

    void setEndGameDate(Date endGameDate);

    void onGameStart();

    void onDeathMatchStart();

    void onGameEnd();

    void onKill(IBedWarsPlayer killer, IBedWarsPlayer victim);

    void onBedBreak(IBedWarsPlayer breaker, Location bedLoc);

    OperationResult quitFromGame(IBedWarsPlayer player);

    Boolean kickOfTheGame(IBedWarsPlayer player, String cause);

    OperationResult joinToGame(IBedWarsPlayer player);

    void updatePlayersAmount();

    OperationResult giveWaitStartGameItems(IBedWarsPlayer p);
}
