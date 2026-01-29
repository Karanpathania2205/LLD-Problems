package TicTacToe;

interface MoveStrategy {
    int[] decideMove(Board board, Symbol symbol);
}

