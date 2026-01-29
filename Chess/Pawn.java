package Chess;

class Pawn extends Piece {

    Pawn(PieceColor color, Position position) {
        super(color, position);
    }

    @Override
    boolean isValidMove(Board board, Position to) {
        int direction = (color == PieceColor.WHITE) ? -1 : 1;
        return to.col == position.col &&
                to.row - position.row == direction &&
                board.isEmpty(to);
    }
}

