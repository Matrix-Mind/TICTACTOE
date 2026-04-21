import java.util.Random;

public class TICTACTOE {

    public static char[][] initializeBoard() {
        char[][] board = new char[3][3];
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                board[row][col] = '-';
            }
        }
        return board;
    }

    public static void printBoard(char[][] board) {
        System.out.println("-------------");
        for (int row = 0; row < 3; row++) {
            System.out.print("| ");
            for (int col = 0; col < 3; col++) {
                System.out.print(board[row][col] + " | ");
            }
            System.out.println();
            System.out.println("-------------");
        }
    }

    public static char[] performToss() {
        Random random  = new Random();
        int tossResult = random.nextInt(2);

        char[] gameState = new char[3]; 
        if (tossResult == 0) {
            gameState[0] = '1'; 
            gameState[1] = 'X'; 
            gameState[2] = 'O'; 
            System.out.println("Toss Result: Player 1 goes first!");
        } else {
            
            gameState[0] = '2'; 
            gameState[1] = 'O'; 
            gameState[2] = 'X'; 
            System.out.println("Toss Result: Player 2 goes first!");
        }

        System.out.println("Player 1 Symbol: " + gameState[1]);
        System.out.println("Player 2 Symbol: " + gameState[2]);
        System.out.println("Current Player:  Player " + gameState[0]);

        return gameState;
    }

    public static void main(String[] args) {
        char[][] board = initializeBoard();
        System.out.println("Welcome to Tic-Tac-Toe!");
        System.out.println();
        printBoard(board);

        System.out.println();

        char[] gameState = performToss();
    }
}