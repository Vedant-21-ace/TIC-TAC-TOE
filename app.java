public class BoardUtils {
    // This is the starting point the computer is looking for
    public static void main(String[] args) {
        int slot = 5; // Example input
        convertSlotToIndices(slot);
    }

    public static void convertSlotToIndices(int slot) {
        int index = slot - 1;
        int row = index / 3;
        int col = index % 3;
        System.out.println("Slot " + slot + " is Row: " + row + ", Col: " + col);
    }
}
