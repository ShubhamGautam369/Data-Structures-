public class chakeNoIsPowerOfTwo {
    public static boolean isPowerOfTwo(int n) {
        if (n <= 0) {
            return false; // Negative numbers or zero can't be powers of 2
        }
        while (n % 2 == 0) { // If the number is divisible by 2
            n /= 2; // Keep dividing by 2
        } 
        // If the result is 1, then it was a power of 2
         return n == 1;
     }
    public static void main(String[] args) {
        int number = 16;
        if (isPowerOfTwo(number)) {
            System.out.println(number + " is a power of 2.");
        } else {
            System.out.println(number + " is not a power of 2.");
         }
    }
    
}
