package org.example.PlatformGame;

import java.util.List;

public class PlatformGame {
    private Level level;
    private GameMap gameMap;
    private List<Platform> platforms;
    private Player player;
    private List<Opponent> opponents;
    private List<Treasure> treasures;
    private double score;
    private String playerName;
    private Image avatar;

    public PlatformGame(String playerName, Level initialLevel, GameMap gameMap,
                        Player player, Image avatar,
                        List<Platform> platforms,
                        List<Opponent> opponents,
                        List<Treasure> treasures) {
        this.playerName = playerName;
        this.level = initialLevel;
        this.gameMap = gameMap;
        this.player = player;
        this.avatar = avatar;
        this.platforms = platforms;
        this.opponents = opponents;
        this.treasures = treasures;
        this.score = 0;
    }

    public void changeLevel() {
        if (level != null) {
            level = level.getNextLevel();
        }
    }

    public void movePlayer(int direction) {
        switch (direction) {
            case 1:
                player.up();
                break;
            case 2:
                player.down();
                break;
            case 3:
                player.forward();
                break;
            case 4:
                player.backward();
                break;
            default:
                player.stop();
        }
    }
}
