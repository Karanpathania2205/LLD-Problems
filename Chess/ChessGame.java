package Chess;

public class ChessGame {
    public static void main(String[] args) {

        Player white = new Player("P1", PieceColor.WHITE);
        Player black = new Player("P2", PieceColor.BLACK);

        Game game = new Game(white, black);

        King whiteKing = new King(PieceColor.WHITE, new Position(7, 4));
        King blackKing = new King(PieceColor.BLACK, new Position(0, 4));

        white.addPiece(whiteKing);
        black.addPiece(blackKing);

        game.board.placePiece(whiteKing);
        game.board.placePiece(blackKing);

        game.makeMove(whiteKing, new Position(6, 4));
        game.makeMove(blackKing, new Position(1, 4));

        System.out.println("Game running successfully");
    }
}
