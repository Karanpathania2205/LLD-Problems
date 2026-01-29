package Chess;

import java.util.ArrayList;
import java.util.List;

class Player {
    String id;
    PieceColor color;
    List<Piece> pieces = new ArrayList<>();

    Player(String id, PieceColor color) {
        this.id = id;
        this.color = color;
    }

    void addPiece(Piece piece) {
        pieces.add(piece);
    }
}

