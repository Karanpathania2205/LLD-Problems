package TicTacToe;

import java.util.Scanner;

class HumanMoveStrategy implements MoveStrategy {
    private final Scanner scanner = new Scanner(System.in);

    public int[] decideMove(Board board, Symbol symbol) {
        System.out.print("Enter row and column: ");
        return new int[]{scanner.nextInt(), scanner.nextInt()};
    }
}

