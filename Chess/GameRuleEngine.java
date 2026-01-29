package Chess;

import java.util.List;

class GameRuleEngine {

    boolean isMoveLegal(Game game, Piece piece, Position to) {
        if (!game.board.isInside(to)) return false;
        if (!piece.isValidMove(game.board, to)) return false;

        Piece target = game.board.getPiece(to);
        return target == null || target.getColor() != piece.getColor();
    }

    boolean isKingInCheck(Game game, PieceColor color) {
        Position kingPos = findKing(game, color);

        for (Player p : List.of(game.whitePlayer, game.blackPlayer)) {
            if (p.color != color) {
                for (Piece piece : p.pieces) {
                    if (piece.isValidMove(game.board, kingPos)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private Position findKing(Game game, PieceColor color) {
        for (Player p : List.of(game.whitePlayer, game.blackPlayer)) {
            if (p.color == color) {
                for (Piece piece : p.pieces) {
                    if (piece instanceof King) {
                        return piece.getPosition();
                    }
                }
            }
        }
        throw new RuntimeException("King not found");
    }
}

