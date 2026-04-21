import java.util.Scanner;

public class Game {
    public static void main(String[] args) {
        // 1. Setup the Board
        char[][] board = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
        };
        Scanner scanner = new Scanner(System.in);

        // 2. Get User Input (UC3)
        int slot = getSlotChoice(scanner);

        // 3. Convert to Indices (UC4)
        int row = (slot - 1) / 3;
        int col = (slot - 1) % 3;

        // 4. Validate the Move (UC5)
        if (isValidMove(board, row, col)) {
            board[row][col] = 'X'; // Place the move
            System.out.println("Move accepted!");
        } else {
            System.out.println("Move rejected!");
        }
    }

    // UC3 Method
    public static int getSlotChoice(Scanner scanner) {
        System.out.print("Enter slot (1-9): ");
        return scanner.nextInt();
    }

    // UC5 Method
    public static boolean isValidMove(char[][] board, int row, int col) {
        if (row < 0 || row > 2 || col < 0 || col > 2) return false;
        return board[row][col] == ' ';
    }
}
