

public class checkevenorodd {
    public static void main(String[] args) {
        int num = 13;

        // Convert to binary
        String binary = Integer.toBinaryString(num);
        System.out.println("Binary: " + binary);

        // Extract last bit
        int lastBit = num & 1;
        System.out.println("Last bit: " + lastBit);

        // Check even or odd
        if (lastBit == 0) {
            System.out.println("Even");
        } else {
            System.out.println("Odd");
        }
    }
}