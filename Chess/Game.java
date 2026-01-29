package Chess;

class Game {
    Board board = new Board();
    Player whitePlayer;
    Player blackPlayer;
    Player currentTurn;
    GameStatus status = GameStatus.IN_PROGRESS;

    GameRuleEngine ruleEngine = new GameRuleEngine();

    Game(Player white, Player black) {
        this.whitePlayer = white;
        this.blackPlayer = black;
        this.currentTurn = white;
    }

    void makeMove(Piece piece, Position to) {
        if (piece.getColor() != currentTurn.color)
            throw new IllegalStateException("Not your turn");

        if (!ruleEngine.isMoveLegal(this, piece, to))
            throw new IllegalArgumentException("Illegal move");

        board.movePiece(piece, to);
        switchTurn();
    }

    private void switchTurn() {
        currentTurn = (currentTurn == whitePlayer) ? blackPlayer : whitePlayer;
    }
}

