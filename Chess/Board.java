package Chess;

class Board {
    private final int size = 8;
    private Piece[][] grid = new Piece[size][size];

    boolean isInside(Position p) {
        return p.row >= 0 && p.row < size && p.col >= 0 && p.col < size;
    }

    boolean isEmpty(Position p) {
        return isInside(p) && grid[p.row][p.col] == null;
    }

    Piece getPiece(Position p) {
        if (!isInside(p)) return null;
        return grid[p.row][p.col];
    }

    void placePiece(Piece piece) {
        Position p = piece.getPosition();
        grid[p.row][p.col] = piece;
    }

    void movePiece(Piece piece, Position to) {
        Position from = piece.getPosition();
        grid[from.row][from.col] = null;
        piece.setPosition(to);
        grid[to.row][to.col] = piece;
    }
}

