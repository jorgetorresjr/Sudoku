package org.sudoku;

public class Game {
    private static Board board;

    public static void startGame() {
         board = new Board();
        System.out.println("Novo jogo iniciado!");
    }

    public static void putNumber(int row, int col, String value) {
        Square square = board.getSquare(row, col);
        if(square.isFixed()) {
            System.out.println("Não é possivel atualizar um valor fixo!");
            return;
        }

        if(board.isValid(row, col, value)) {
            board.getSquare(row, col).setValue(value);
            System.out.println("Número " + value + " colocado com sucesso!");
        } else {
            System.out.println("Ação inválida!");
        }
    }

    public static void removeNumber(int row, int col) {
        Square square = board.getSquare(row, col);
        if(!square.isFixed() && !square.getValue().equals(".")) {
            String number = square.getValue();
            square.setValue(".");
            System.out.println("Número " + number + " removido com sucesso!");
        } else {
            System.out.println("Não foi possível remover o número!");
        }
    }
    public static void printBoard() {
        for (int i = 0; i < 9; i++) {
            if (i % 3 == 0 && i != 0) {
                System.out.println("------+-------+------");
            }
            for (int j = 0; j < 9; j++) {
                if (j % 3 == 0 && j != 0) {
                    System.out.print("| ");
                }
                System.out.print(board.getSquare(i, j).getValue() + " ");
            }
            System.out.println();
        }
    }

    public static void gameStatus() {
        boolean finished = true;

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                String value = board.getSquare(i, j).getValue();
                if (value.equals(".") || !board.isValid(i, j, value)) {
                    finished = false;
                }
            }
        }
        System.out.println(finished ? "Jogo finalizado" : "Ainda há espaços a serem preenchidos!");
    }
    public static void clearBoard() {
        board = new Board();
        System.out.println("Tabela limpa!");
    }
    public static void endGame() {
        System.out.println("Jogo encerrado!");
        System.exit(0);
    }
}
