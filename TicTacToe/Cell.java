package TicTacToe;

class Cell {
    int row;
    int col;
    Symbol symbol;

    Cell(int row, int col) {
        this.row = row;
        this.col = col;
        this.symbol = Symbol.EMPTY;
    }
}

