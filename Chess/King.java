package Chess;

class King extends Piece {

    King(PieceColor color, Position position) {
        super(color, position);
    }

    @Override
    boolean isValidMove(Board board, Position to) {
        int dr = Math.abs(position.row - to.row);
        int dc = Math.abs(position.col - to.col);
        return dr <= 1 && dc <= 1;
    }
}

