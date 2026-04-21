import java.util.Scanner; // 1. Must have this at the very top!

public class Main {
    public static void main(String[] args) {
        // We create the scanner once here
        Scanner scanner = new Scanner(System.in);
        
        // Calling the method
        int slot = getSlotChoice(scanner);
        System.out.println("You chose slot: " + slot);
    }

    // 2. This method must be 'static' if called from main
    public static int getSlotChoice(Scanner scanner) {
        int slot = -1;
        while (slot < 1 || slot > 9) {
            System.out.print("Enter a slot (1-9): ");
            String input = scanner.nextLine(); 
            
            try {
                slot = Integer.parseInt(input); 
                if (slot < 1 || slot > 9) {
                    System.out.println("Out of range! Pick 1-9.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
        return slot;
    }
}
