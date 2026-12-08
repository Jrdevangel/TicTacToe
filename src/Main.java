import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        char[][] board = new char[3][3];
        Scanner scanner = new Scanner(System.in);

        initializeBoard(board);
        printBoard(board);

        System.out.println("Is the board full? " + isBoardFull(board));

        char[][] testBoard = {
                {'X', 'O', 'X'},
                {'O', 'X', 'O'},
                {'O', 'X', 'O'}
        };

        System.out.println("Is the test board full? " + isBoardFull(testBoard));

        playerMove(board, scanner);
        printBoard(board);

        computerMove(board);
        printBoard(board);

        scanner.close();
    }

    public static void initializeBoard(char[][] board) {

        for (char[] row : board) {
            Arrays.fill(row, ' ');
        }
    }

    public static void printBoard(char[][] board) {

        for (int i = 0; i < board.length; i++) {

            for (int j = 0; j < board[i].length; j++) {

                System.out.print(" " + board[i][j] + " ");

                if (j < board[i].length - 1) {
                    System.out.print("|");
                }
            }

            System.out.println();

            if (i < board.length - 1) {
                System.out.println("---+---+---");
            }
        }
    }

    public static void playerMove(char[][] board, Scanner scanner) {

        int row;
        int column;

        while (true) {

            System.out.print("Enter row (1-3): ");
            row = scanner.nextInt() - 1;

            System.out.print("Enter column (1-3): ");
            column = scanner.nextInt() - 1;

            if (isValidMove(board, row, column)) {

                board[row][column] = 'X';
                break;

            } else {

                System.out.println("Invalid move. Try again.");
            }
        }
    }

    public static void computerMove(char[][] board) {

        Random random = new Random();

        int row;
        int column;

        do {
            row = random.nextInt(board.length);
            column = random.nextInt(board[row].length);

        } while (!isValidMove(board, row, column));

        board[row][column] = 'O';

        System.out.println("Computer played at row " + (row + 1)
                + ", column " + (column + 1));
    }

    public static boolean isValidMove(char[][] board, int row, int column) {

        return row >= 0 && row < board.length &&
                column >= 0 && column < board[row].length &&
                board[row][column] == ' ';
    }

    public static boolean isBoardFull(char[][] board) {

        for (char[] row : board) {

            for (char cell : row) {

                if (cell == ' ') {
                    return false;
                }
            }
        }

        return true;
    }
}