import java.util.Random;

/**
 * Goal: Randomly decide which player starts and assign symbols (X/O).
 * Actors: Game System
 * Concepts: Random Generation, Conditional Logic, State Management
 */
public class TicTacToeInitializer {

    // Game State Variables
    private String player1Name = "Player 1";
    private String player2Name = "Player 2";
    private String currentPlayer;
    private char player1Symbol;
    private char player2Symbol;

    public void initializeGame() {
        System.out.println("--- Starting New Game ---");
        
        // 1. Random Number Generation (Toss)
        Random random = new Random();
        int toss = random.nextInt(2); // Generates 0 or 1
        
        // 2. Conditional Logic for Assignment
        if (toss == 0) {
            // Player 1 wins the toss
            this.currentPlayer = player1Name;
            this.player1Symbol = 'X'; // X typically goes first
            this.player2Symbol = 'O';
            System.out.println(player1Name + " wins the toss.");
        } else {
            // Player 2 wins the toss
            this.currentPlayer = player2Name;
            this.player2Symbol = 'X'; // X typically goes first
            this.player1Symbol = 'O';
            System.out.println(player2Name + " wins the toss.");
        }

        // Output results (Store state)
        System.out.println("Setup Complete:");
        System.out.println(player1Name + " is: " + player1Symbol);
        System.out.println(player2Name + " is: " + player2Symbol);
        System.out.println("First player: " + currentPlayer);
    }

    // Getters to retrieve the state for further gameplay
    public String getCurrentPlayer() { return currentPlayer; }
    public char getPlayer1Symbol() { return player1Symbol; }
    public char getPlayer2Symbol() { return player2Symbol; }

    public static void main(String[] args) {
        TicTacToeInitializer game = new TicTacToeInitializer();
        game.initializeGame();
    }
}
