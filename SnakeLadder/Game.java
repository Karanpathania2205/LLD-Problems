package SnakeLadder;

import java.util.LinkedList;
import java.util.Queue;

public class Game {
    private final Board board;
    private final Queue<PlayerGame> players;
    private final Dice dice;
    private PlayerGame winner;

    public Game(Board board) {
        this.board = board;
        this.players = new LinkedList<>();
        this.dice = new Dice();
    }

    public void addPlayer(Player player) {
        players.add(new PlayerGame(player));
    }

    public void start() {
        while (winner == null) {
            PlayerGame current = players.poll();
            int roll = dice.roll();

            int nextPos = current.getPosition() + roll;
            if (nextPos <= board.getSize()) {
                nextPos = board.getNextPosition(nextPos);
                current.setPosition(nextPos);
            }

            System.out.println(
                    current.getPlayer().getName() +
                            " rolled " + roll +
                            " -> position " + current.getPosition()
            );

            if (current.getPosition() == board.getSize()) {
                winner = current;
                System.out.println("🏆 Winner is " + current.getPlayer().getName());
                return;
            }

            players.add(current);
        }
    }
}

