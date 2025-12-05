package game;

import utils.GameUtils;
import java.util.Random;

public class AIPlayer extends Player {
    public AIPlayer(char symbol) {
        super(symbol);
    }

    @Override
    public void makeMove(char[][] board) {
        Random rand = new Random();
        int row, col;
        do {
            row = rand.nextInt(3);
            col = rand.nextInt(3);
        } while (!GameUtils.isValidMove(board, row, col));

        board[row][col] = this.symbol;
        System.out.println("AI chooses: " + (row + 1) + " " + (col + 1));
    }
}
