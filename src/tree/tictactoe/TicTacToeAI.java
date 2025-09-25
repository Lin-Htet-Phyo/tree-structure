package tree.tictactoe;

import java.util.Scanner;

public class TicTacToeAI {
    static char[][] board = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
    };

    // Print board
    static void printBoard() {
        for (int i = 0; i < 3; i++) {
            System.out.println(" " + board[i][0] + " | " + board[i][1] + " | " + board[i][2]);
            if (i < 2) {
                System.out.println("---+---+---");
            }
        }
        System.out.println();
    }

    // Check winner
    static char checkWinner() {
        // Rows & Columns
        for (int i = 0; i < 3; i++) {
            if (board[i][0] != ' ' && board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
                return board[i][0];
            }
            if (board[0][i] != ' ' && board[0][i] == board[1][i] && board[1][i] == board[2][i]) {
                return board[0][i];
            }
        }
        // Diagonals
        if (board[0][0] != ' ' && board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
            return board[0][0];
        }
        if (board[0][2] != ' ' && board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
            return board[0][2];
        }

        return ' '; // No winner yet
    }

    // Check if board is full
    static boolean isFull() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    // Minimax Algorithm
    static int minimax(boolean isMaximizing) {
        char winner = checkWinner();
        if (winner == 'O') {
            return +10; // AI wins
        }
        if (winner == 'X') {
            return -10; // Human wins
        }
        if (isFull()) {
            return 0;       // Draw
        }

        if (isMaximizing) {
            int bestScore = Integer.MIN_VALUE;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (board[i][j] == ' ') {
                        board[i][j] = 'O';
                        int score = minimax(false);
                        board[i][j] = ' ';
                        bestScore = Math.max(score, bestScore);
                    }
                }
            }
            return bestScore;
        } else {
            int bestScore = Integer.MAX_VALUE;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (board[i][j] == ' ') {
                        board[i][j] = 'X';
                        int score = minimax(true);
                        board[i][j] = ' ';
                        bestScore = Math.min(score, bestScore);
                    }
                }
            }
            return bestScore;
        }
    }

    // Best move for AI
    static int[] findBestMove() {
        int bestScore = Integer.MIN_VALUE;
        int[] move = new int[2];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    board[i][j] = 'O'; // AI move
                    int score = minimax(false);
                    board[i][j] = ' ';
                    if (score > bestScore) {
                        bestScore = score;
                        move[0] = i;
                        move[1] = j;
                    }
                }
            }
        }
        return move;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Tic-Tac-Toe! You are X, Computer is O.");
        printBoard();

        while (true) {
            // Human turn
            System.out.print("Enter your move (row[0-2] and col[0-2]): ");
            int r = sc.nextInt();
            int c = sc.nextInt();
            if (board[r][c] != ' ') {
                System.out.println("Invalid move, try again!");
                continue;
            }
            board[r][c] = 'X';
            printBoard();

            if (checkWinner() == 'X') {
                System.out.println("🎉 You win!");
                break;
            }
            if (isFull()) {
                System.out.println("🤝 It's a draw!");
                break;
            }

            // Computer turn
            System.out.println("Computer's turn:");
            int[] bestMove = findBestMove();
            board[bestMove[0]][bestMove[1]] = 'O';
            printBoard();

            if (checkWinner() == 'O') {
                System.out.println("💻 Computer wins!");
                break;
            }
            if (isFull()) {
                System.out.println("🤝 It's a draw!");
                break;
            }
        }
    }
}
