package TicTacToe;

import java.util.LinkedList;
import java.util.Queue;

class Game {
    private final Board board;
    private final Queue<Player> players;
    private GameStatus status;

    Game(int size, Player p1, Player p2) {
        this.board = new Board(size);
        this.players = new LinkedList<>();
        players.add(p1);
        players.add(p2);
        this.status = GameStatus.IN_PROGRESS;
    }

    void start() {
        while (status == GameStatus.IN_PROGRESS) {
            Player current = players.poll();
            boolean validMove = false;

            while (!validMove) {
                int[] move = current.makeMove(board);
                validMove = board.makeMove(move[0], move[1], current.getSymbol());
            }

            if (board.checkWin(current.getSymbol())) {
                status = GameStatus.FINISHED;
                System.out.println(current.getName() + " wins!");
                return;
            }

            if (board.isFull()) {
                status = GameStatus.DRAW;
                System.out.println("Game Draw!");
                return;
            }

            players.add(current);
        }
    }
}

