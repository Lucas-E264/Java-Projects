import java.util.Random;
import java.util.Scanner;

public class TicTacToe {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        Random computer = new Random();
        int[][] board = new int[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = 0; // 0 represents an empty cell
            }
        }
        boolean gameOver = false;
        while(!gameOver) {
            displayBoard(board);
            System.out.print("Enter your move (row and column): ");
            int row = scnr.nextInt();
            int col = scnr.nextInt();
            if (board[row][col] == 0) {
                board[row][col] = 1; // 1 represents the player's move
            } else {
                System.out.println("Invalid move. Try again.");
            }
        }
    }
    public static void displayBoard(int[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static boolean checkWin(int[][] board, int player) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player) {
                return true;
            }
            if (board[0][i] == player && board[1][i] == player && board[2][i] == player) {
                return true;
            }
        }
        if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {
            return true;
        }
        if (board[0][2] == player && board[1][1] == player && board[2][0] == player) {
            return true;
        }
        return false;
    }
}