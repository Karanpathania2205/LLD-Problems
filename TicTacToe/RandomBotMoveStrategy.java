package TicTacToe;

import java.util.Random;

class RandomBotMoveStrategy implements MoveStrategy {
    private final Random random = new Random();

    public int[] decideMove(Board board, Symbol symbol) {
        int n = board.getSize();
        return new int[]{random.nextInt(n), random.nextInt(n)};
    }
}

