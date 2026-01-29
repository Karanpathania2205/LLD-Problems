package SnakeLadder;

import java.util.List;

public class SnakeMain {
    public static void main(String[] args) {

        Board board = new Board(
                100,
                List.of(
                        new Snake(99, 10),
                        new Snake(70, 30)
                ),
                List.of(
                        new Ladder(5, 25),
                        new Ladder(40, 89)
                )
        );

        Game game = new Game(board);

        game.addPlayer(new Player("P1", "Karan"));
        game.addPlayer(new Player("P2", "Rahul"));

        game.start();
    }
}

