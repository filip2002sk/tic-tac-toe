import java.util.Random;
import java.util.Scanner;

public class TicTacToePVC {
    private static char[][] board = new char[3][3];
    private static char humanPlayer = 'X';
    private static char computerPlayer = 'O';
    private static char currentPlayer = humanPlayer;

    // 1 = Easy, 2 = Medium, 3 = Hard
    private static int difficulty;

    private static Random random = new Random();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        initBoard();

        difficulty = readDifficulty(scanner);
        System.out.println("Tic-Tac-Toe: Human (X) vs Computer (O)");

        while (true) {
            printBoard();

            if (currentPlayer == humanPlayer) {
                int row = readInt(scanner, "Enter row (0-2): ");
                int col = readInt(scanner, "Enter column (0-2): ");

                if (!makeMove(row, col, humanPlayer)) {
                    System.out.println("Invalid move, try again!");
                    continue;
                }
            } else {
                computerMove();
            }

            if (checkWin(currentPlayer)) {
                printBoard();
                System.out.println(currentPlayer == humanPlayer ? "You win!" : "Computer wins!");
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

    private static int readDifficulty(Scanner scanner) {
        while (true) {
            System.out.println("Choose difficulty:");
            System.out.println("1 - Easy");
            System.out.println("2 - Medium");
            System.out.println("3 - Hard");
            System.out.print("Your choice: ");

            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                if (value >= 1 && value <= 3) {
                    return value;
                } else {
                    System.out.println("Please enter 1, 2 or 3!");
                }
            } else {
                System.out.println("Invalid input! Please enter a number!");
                scanner.next();
            }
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

    private static boolean makeMove(int row, int col, char player) {
        if (board[row][col] != ' ') return false;
        board[row][col] = player;
        return true;
    }

    private static void computerMove() {
        System.out.println("Computer is making a move...");
        switch (difficulty) {
            case 1 -> randomMove();
            case 2 -> mediumMove();
            case 3 -> bestMove();
        }
    }

    // EASY - random move
    private static void randomMove() {
        int row, col;
        do {
            row = random.nextInt(3);
            col = random.nextInt(3);
        } while (!makeMove(row, col, computerPlayer));
    }

    // MEDIUM - try to win or block
    private static void mediumMove() {
        if (tryWinOrBlock(computerPlayer)) return;
        if (tryWinOrBlock(humanPlayer)) return;
        randomMove();
    }

    // HARD - minimax (unbeatable)
    private static void bestMove() {
        int bestScore = Integer.MIN_VALUE;
        int bestRow = -1, bestCol = -1;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    board[i][j] = computerPlayer;
                    int score = minimax(false);
                    board[i][j] = ' ';
                    if (score > bestScore) {
                        bestScore = score;
                        bestRow = i;
                        bestCol = j;
                    }
                }
            }
        }
        board[bestRow][bestCol] = computerPlayer;
    }

    private static int minimax(boolean isMaximizing) {
        if (checkWin(computerPlayer)) return 10;
        if (checkWin(humanPlayer)) return -10;
        if (isDraw()) return 0;

        if (isMaximizing) {
            int bestScore = Integer.MIN_VALUE;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (board[i][j] == ' ') {
                        board[i][j] = computerPlayer;
                        bestScore = Math.max(bestScore, minimax(false));
                        board[i][j] = ' ';
                    }
                }
            }
            return bestScore;
        } else {
            int bestScore = Integer.MAX_VALUE;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (board[i][j] == ' ') {
                        board[i][j] = humanPlayer;
                        bestScore = Math.min(bestScore, minimax(true));
                        board[i][j] = ' ';
                    }
                }
            }
            return bestScore;
        }
    }

    private static boolean tryWinOrBlock(char player) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    board[i][j] = player;
                    if (checkWin(player)) {
                        board[i][j] = computerPlayer;
                        return true;
                    }
                    board[i][j] = ' ';
                }
            }
        }
        return false;
    }

    private static void switchPlayer() {
        currentPlayer = (currentPlayer == humanPlayer) ? computerPlayer : humanPlayer;
    }

    private static boolean checkWin(char player) {
        // rows and columns
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player)
                return true;
            if (board[0][i] == player && board[1][i] == player && board[2][i] == player)
                return true;
        }
        // diagonals
        if (board[0][0] == player && board[1][1] == player && board[2][2] == player)
            return true;
        if (board[0][2] == player && board[1][1] == player && board[2][0] == player)
            return true;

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
