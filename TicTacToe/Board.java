package TicTacToe;

class Board {
    private final int size;
    private final Cell[][] cells;

    Board(int size) {
        this.size = size;
        this.cells = new Cell[size][size];
        initialize();
    }

    private void initialize() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                cells[i][j] = new Cell(i, j);
            }
        }
    }

    boolean makeMove(int row, int col, Symbol symbol) {
        if (cells[row][col].symbol != Symbol.EMPTY) {
            return false;
        }
        cells[row][col].symbol = symbol;
        return true;
    }

    boolean checkWin(Symbol symbol) {
        // Rows & Columns
        for (int i = 0; i < size; i++) {
            if (checkRow(i, symbol) || checkCol(i, symbol)) return true;
        }
        // Diagonals
        return checkDiagonals(symbol);
    }

    private boolean checkRow(int row, Symbol symbol) {
        for (int col = 0; col < size; col++) {
            if (cells[row][col].symbol != symbol) return false;
        }
        return true;
    }

    private boolean checkCol(int col, Symbol symbol) {
        for (int row = 0; row < size; row++) {
            if (cells[row][col].symbol != symbol) return false;
        }
        return true;
    }

    private boolean checkDiagonals(Symbol symbol) {
        boolean left = true, right = true;
        for (int i = 0; i < size; i++) {
            if (cells[i][i].symbol != symbol) left = false;
            if (cells[i][size - i - 1].symbol != symbol) right = false;
        }
        return left || right;
    }

    boolean isFull() {
        for (Cell[] row : cells) {
            for (Cell cell : row) {
                if (cell.symbol == Symbol.EMPTY) return false;
            }
        }
        return true;
    }

    int getSize() {
        return size;
    }
}

