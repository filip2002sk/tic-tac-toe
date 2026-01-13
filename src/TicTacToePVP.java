import java.util.Scanner;

public class TicTacToePVP {
    private static char[][] board = new char [3][3];
    private static char currentPlayer = 'X';

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        initBoard();

        while (true) {
            printBoard();

            System.out.println("Current player: " + currentPlayer);
            int row = readInt(scanner, "Enter row (0-2): ");
            int col = readInt(scanner, "Enter column (0-2): ");

            if (!makeMove(row, col)) {
                System.out.println("Invalid move, try again!");
                continue;
            }

            if (checkWin()) {
                printBoard();
                System.out.println("Player " + currentPlayer + " wins!");
                break;
            }

            if (isDraw()) {
                printBoard();
                System.out.println("Draw!");
                break;
            }

            switchPlayer();
        }
        scanner.close();
    }

    private static void initBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
    }

    private static void printBoard() {
        System.out.println("\n-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println("\n-------------");
        }
    }

    // Reads an integer and rejects Strings and Doubles
    private static int readInt(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);

            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                if (value >= 0 && value <= 2) {
                    return value;
                } else {
                    System.out.println("Number must be between 0 and 2!");
                }
            } else {
                System.out.println("Invalid input! Please enter an integer!");
                scanner.next();
                // discards invalid input (String or Double)
            }
        }
    }

    private static boolean makeMove(int row, int col) {
        if (board[row][col] != ' ') return false;
        board[row][col] = currentPlayer;
        return true;
    }

    private static void switchPlayer() {
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }

    private static boolean checkWin() {
        // rows and columns
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == currentPlayer && board[i][1] == currentPlayer && board[i][2] == currentPlayer) return true;
            if (board[0][i] == currentPlayer && board [1][i] == currentPlayer && board[2][i] == currentPlayer) return true;
        }
        // diagonals
        if (board[0][0] == currentPlayer && board[1][1] == currentPlayer && board[2][2] == currentPlayer) return true;
        if (board[0][2] == currentPlayer && board[1][1] == currentPlayer && board[2][0] == currentPlayer) return true;

        return false;
    }

    private static boolean isDraw() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') return false;
            }
        }
        return true;
    }
}
