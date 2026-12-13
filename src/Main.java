import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        char[][] board = new char[3][3];

        char[][] testBoard = {
                {' ', ' ', 'X'},
                {' ', 'X', ' '},
                {'X', ' ', ' '}
        };

        System.out.println("Player wins: " + checkWinner(testBoard, 'X'));
        System.out.println("Computer wins: " + checkWinner(testBoard, 'O'));

        Scanner scanner = new Scanner(System.in);

        initializeBoard(board);
        printBoard(board);

        while (!isBoardFull(board)) {

            playerMove(board, scanner);
            printBoard(board);

            if (!isBoardFull(board)) {

                computerMove(board);
                printBoard(board);
            }
        }

        System.out.println("Game over! The board is full.");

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

    public static boolean checkWinner(char[][] board, char symbol) {

        for (int i = 0; i < board.length; i++) {

            if (board[i][0] == symbol &&
                    board[i][1] == symbol &&
                    board[i][2] == symbol) {

                return true;
            }
        }

        for (int j = 0; j < board[0].length; j++) {

            if (board[0][j] == symbol &&
                    board[1][j] == symbol &&
                    board[2][j] == symbol) {

                return true;
            }
        }

        if (board[0][0] == symbol &&
                board[1][1] == symbol &&
                board[2][2] == symbol) {

            return true;
        }

        // Check secondary diagonal
        if (board[0][2] == symbol &&
                board[1][1] == symbol &&
                board[2][0] == symbol) {

            return true;
        }

        return false;
    }
}