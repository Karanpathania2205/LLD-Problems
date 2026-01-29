package Chess;

abstract class Piece {
    protected PieceColor color;
    protected Position position;

    Piece(PieceColor color, Position position) {
        this.color = color;
        this.position = position;
    }

    PieceColor getColor() {
        return color;
    }

    Position getPosition() {
        return position;
    }

    void setPosition(Position position) {
        this.position = position;
    }

    abstract boolean isValidMove(Board board, Position to);
}

