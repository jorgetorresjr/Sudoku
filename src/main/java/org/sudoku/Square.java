package org.sudoku;

public class Square {
    private String value;
    private int row;
    private int col;
    private boolean fixed;

    public Square(int row, int col, String value, boolean fixed) {
        this.value = value;
        this.row = row;
        this.col = col;
        this.fixed = fixed;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public int getRow() {
        return row;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public int getCol() {
        return col;
    }

    public void setCol(int col) {
        this.col = col;
    }

    public boolean isFixed() {
        return fixed;
    }

    public void setFixed(boolean fixed) {
        this.fixed = fixed;
    }
}
