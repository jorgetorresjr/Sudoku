package org.sudoku;

public class Board {
    private Square[][] board;

    public Board() {
        String[][] initial = {
                {"5","3",".",".","7",".",".",".","."},
                {"6",".",".","1","9","5",".",".","."},
                {".","9","8",".",".",".",".","6","."},
                {"8",".",".",".","6",".",".",".","3"},
                {"4",".",".","8",".","3",".",".","1"},
                {"7",".",".",".","2",".",".",".","6"},
                {".","6",".",".",".",".","2","8","."},
                {".",".",".","4","1","9",".",".","5"},
                {".",".",".",".","8",".",".","7","9"}
        };

        board = new Square[9][9];
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                String value = initial[row][col];
                boolean fixed = !value.equals(".");
                board[row][col] = new Square(row, col, value, fixed);
            }
        }
    }

    public Square getSquare(int row, int col) {
        return board[row][col];
    }

    public void setSquare(int row, int col, Square square) {
        board[row][col] = square;
    }

    public void setNumber(int row, int col, String number) {
        board[row][col].setValue(number);
    }

    public boolean isValid(int row, int col, String value) {
        for (int i = 0; i < 9; i++) {
            if(board[row][i] != null && board[row][i].getValue().equals(value)) {
                return false;
            }
        }

        for (int j = 0; j < 9; j++) {
            if(board[j][col] != null && board[j][col].getValue().equals(value)) {
                return false;
            }
        }

        int startRow = (row / 3) * 3;
        int startCol = (col / 3) * 3;
        for (int i = startRow; i < startRow + 3; i++) {
            for (int j = startCol; j < startCol + 3; j++) {
                if(board[i][j] != null && board[i][j].getValue().equals(value)) {
                    return false;
                }
            }
        }
        return true;
    }
}
