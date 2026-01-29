package SnakeLadder;

import java.util.List;

public class Board {
    private final int size;
    private final List<Snake> snakes;
    private final List<Ladder> ladders;

    public Board(int size, List<Snake> snakes, List<Ladder> ladders) {
        this.size = size;
        this.snakes = snakes;
        this.ladders = ladders;
    }

    public int getSize() {
        return size;
    }

    public int getNextPosition(int position) {
        for (Snake snake : snakes) {
            if (snake.getStart() == position) {
                return snake.getEnd();
            }
        }
        for (Ladder ladder : ladders) {
            if (ladder.getStart() == position) {
                return ladder.getEnd();
            }
        }
        return position;
    }
}

