package tree.tictactoe.builtIn;

import java.util.*;

public class TicTacToe {
    static final char PLAYER = 'X';
    static final char AI = 'O';
    static final char EMPTY = ' ';

    char[] board = new char[9]; // 3x3 board (linear)

    TicTacToe() {
        Arrays.fill(board, EMPTY);
    }

    // Print board
    void printBoard() {
        for (int i = 0; i < 9; i++) {
            System.out.print(board[i] == EMPTY ? "-" : board[i]);
            if ((i + 1) % 3 == 0) {
                System.out.println();
            } else {
                System.out.print(" | ");
            }
        }
        System.out.println();
    }

    // Check winner
    char checkWinner() {
        int[][] winPatterns = {
                {0, 1, 2}, {3, 4, 5}, {6, 7, 8}, // rows
                {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, // cols
                {0, 4, 8}, {2, 4, 6}           // diagonals
        };

        for (int[] p : winPatterns) {
            if (board[p[0]] != EMPTY && board[p[0]] == board[p[1]] && board[p[1]] == board[p[2]]) {
                return board[p[0]];
            }
        }

        for (char c : board) {
            if (c == EMPTY) {
                return EMPTY; // game not over
            }
        }
        return 'D'; // Draw
    }

    // Get available moves
    List<Integer> getAvailableMoves() {
        List<Integer> moves = new ArrayList<>();
        for (int i = 0; i < 9; i++) {
            if (board[i] == EMPTY) {
                moves.add(i);
            }
        }
        return moves;
    }

    // Minimax algorithm with TreeMap to store move -> score
    int minimax(boolean isMaximizing) {
        char winner = checkWinner();
        if (winner == AI) {
            return 10;
        }
        if (winner == PLAYER) {
            return -10;
        }
        if (winner == 'D') {
            return 0;
        }

        // Store scores in TreeMap (sorted)
        TreeMap<Integer, Integer> scores = new TreeMap<>();

        for (int move : getAvailableMoves()) {
            board[move] = isMaximizing ? AI : PLAYER;
            int score = minimax(!isMaximizing);
            scores.put(move, score);
            board[move] = EMPTY;
        }

        return isMaximizing
                ? Collections.max(scores.values()) // AI chooses max
                : Collections.min(scores.values()); // Player chooses min
    }

    // Best move for AI
    int bestMove() {
        int bestScore = Integer.MIN_VALUE;
        int move = -1;

        for (int m : getAvailableMoves()) {
            board[m] = AI;
            int score = minimax(false);
            board[m] = EMPTY;

            if (score > bestScore) {
                bestScore = score;
                move = m;
            }
        }
        return move;
    }

    // Play game
    void play() {
        Scanner sc = new Scanner(System.in);
        System.out.println("🎮 Tic Tac Toe (Player = X, AI = O)");

        while (true) {
            printBoard();
            if (checkWinner() != EMPTY) {
                break;
            }

            // Player move
            System.out.print("Enter position (0-8): ");
            int move = sc.nextInt();
            if (board[move] != EMPTY) {
                System.out.println("❌ Invalid move!");
                continue;
            }
            board[move] = PLAYER;
            if (checkWinner() != EMPTY) {
                break;
            }

            // AI move
            int aiMove = bestMove();
            board[aiMove] = AI;
            System.out.println("🤖 AI chooses position " + aiMove);
        }

        printBoard();
        char winner = checkWinner();
        if (winner == PLAYER) {
            System.out.println("🎉 You Win!");
        } else if (winner == AI) {
            System.out.println("🤖 AI Wins!");
        } else {
            System.out.println("😐 It's a Draw!");
        }
    }

    public static void main(String[] args) {
        new TicTacToe().play();
    }
}
