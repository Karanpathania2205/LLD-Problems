package Chess;

class Bishop extends Piece {

    Bishop(PieceColor color, Position position) {
        super(color, position);
    }

    @Override
    boolean isValidMove(Board board, Position to) {
        return Math.abs(position.row - to.row) ==
                Math.abs(position.col - to.col);
    }
}

