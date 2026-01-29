package Chess;

class Rook extends Piece {

    Rook(PieceColor color, Position position) {
        super(color, position);
    }

    @Override
    boolean isValidMove(Board board, Position to) {
        return position.row == to.row || position.col == to.col;
    }
}

