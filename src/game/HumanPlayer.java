package game;

public class HumanPlayer extends Player {
    public HumanPlayer(char symbol) {
        super(symbol);
    }

    @Override
    public void makeMove(char[][] board) {
        // Human move is handled in TicTacToe.java
    }
}
