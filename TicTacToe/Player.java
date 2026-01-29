package TicTacToe;

class Player {
    private final String id;
    private final String name;
    private final Symbol symbol;
    private final MoveStrategy moveStrategy;

    Player(String id, String name, Symbol symbol, MoveStrategy moveStrategy) {
        this.id = id;
        this.name = name;
        this.symbol = symbol;
        this.moveStrategy = moveStrategy;
    }

    int[] makeMove(Board board) {
        return moveStrategy.decideMove(board, symbol);
    }

    Symbol getSymbol() {
        return symbol;
    }

    String getName() {
        return name;
    }
}

