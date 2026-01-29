package SnakeLadder;

public class PlayerGame {
    private final Player player;
    private int position;

    public PlayerGame(Player player) {
        this.player = player;
        this.position = 0;
    }

    public Player getPlayer() {
        return player;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }
}

