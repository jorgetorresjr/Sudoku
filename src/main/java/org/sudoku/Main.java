package org.sudoku;

import java.util.Scanner;

import static org.sudoku.Game.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("Bem vindo(a) ao Sudoku!");
            System.out.println("\n\nSelecione 1 opção: ");
            System.out.println("\n1- Iniciar novo jogo\n2- Colocar novo número\n3- Remover um número\n4- Verificar jogo\n5- Status do jogo\n6- Limpar\n7- Finalizar jogo");

            int option = sc.nextInt();

            switch (option) {
                case 1:
                    startGame();
                    break;

                case 2:
                    System.out.println("Digite linha, coluna e valor:");
                    int row = sc.nextInt();
                    int col = sc.nextInt();
                    String value = sc.next();

                    putNumber(row, col, value);
                    break;

                case 3:
                    row = sc.nextInt();
                    col = sc.nextInt();

                    removeNumber(row, col);
                    break;

                case 4:
                    printBoard();
                    break;

                case 5:
                    gameStatus();
                    break;

                case 6:
                    clearBoard();
                    break;

                case 7:
                    endGame();
                    break;

                default:
                    break;

            }
        }
    }
}
