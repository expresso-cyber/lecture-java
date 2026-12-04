package loops_questions;

public class Q06_FindFirstPrimeNumber {
    public static void main(String[] args) {

        // Write a program that uses a for loop and a break statement
        // to find the first prime number greater than 100.

        for (int n = 101; ; n++) {
            boolean isPrime = true;

            for (int i = 2; i < n; i++) {
                if (n % i == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.print("First prime number greater than 100 is: " + n);
                break;
            }
        }
    }
}