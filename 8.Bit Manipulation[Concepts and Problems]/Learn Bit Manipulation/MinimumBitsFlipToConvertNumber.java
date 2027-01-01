public class MinimumBitsFlipToConvertNumber {
    public static int minBitFlips(int start, int goal) {
        int xor = start ^ goal;
        int count = 0;

        while (xor != 0) {
            xor &= (xor - 1);
            count++;
        }

        return count;
    }

    public static void main(String[] args) {
        int start1 = 10;
        int goal1 = 7;
        System.out.println("Output: " + minBitFlips(start1, goal1));

        int start2 = 3;
        int goal2 = 4;
        System.out.println("Output: " + minBitFlips(start2, goal2));
    }
}