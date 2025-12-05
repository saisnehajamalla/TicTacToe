package game;

import utils.GameUtils;
import java.util.Scanner;

public class TicTacToe {
    private char[][] board = new char[3][3];
    private Player currentPlayer;

    public TicTacToe() {
        initializeBoard();
        this.currentPlayer = new HumanPlayer('X'); // Human starts first
    }

    private void initializeBoard() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                board[i][j] = ' ';
    }

    public void startGame() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to Tic-Tac-Toe!");
        GameUtils.printBoard(board);

        while (true) {
            System.out.println("Player " + currentPlayer.getSymbol() + ", enter row and column (1-3 1-3): ");
            int row = scanner.nextInt() - 1;
            int col = scanner.nextInt() - 1;

            if (GameUtils.isValidMove(board, row, col)) {
                board[row][col] = currentPlayer.getSymbol();
                GameUtils.printBoard(board);

                if (GameUtils.checkWin(board, currentPlayer.getSymbol())) {
                    System.out.println("🎉 Player " + currentPlayer.getSymbol() + " wins!");
                    break;
                } else if (GameUtils.isBoardFull(board)) {
                    System.out.println("It's a draw! 🏳");
                    break;
                }

                currentPlayer = (currentPlayer instanceof HumanPlayer) ? new AIPlayer('O') : new HumanPlayer('X');
            } else {
                System.out.println("Invalid move, try again.");
            }
        }
        scanner.close();
    }
}
