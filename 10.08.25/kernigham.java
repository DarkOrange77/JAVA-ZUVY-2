public class kernigham {
    // Brian Kernighan’s Algorithm
    public static int countSetBits(int n) {
        int count = 0;
        while (n > 0) {
            n &= (n - 1); // Clear the least significant bit set
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        int number = 29; // Example number
        System.out.println("Number of set bits in " + number + " is: " + countSetBits(number));
    }
}
