package Chess;

class Queen extends Piece {

    Queen(PieceColor color, Position position) {
        super(color, position);
    }

    @Override
    boolean isValidMove(Board board, Position to) {
        int dr = Math.abs(position.row - to.row);
        int dc = Math.abs(position.col - to.col);
        return dr == dc || dr == 0 || dc == 0;
    }
}

