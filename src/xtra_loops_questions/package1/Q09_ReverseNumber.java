package xtra_loops_questions.package1;

import java.util.Scanner;

public class Q09_ReverseNumber {
    public static void main(String[] args) {
//        Exercise 10: Reverse a Number
//        Practice Problem: Input an integer and reverse its digits (for example, 1234 becomes 4321).
//
//        Exercise purpose: To practice building a new number digit by digit while stripping digits off the original, reinforcing the modulus and division pattern used in previous exercises.
//
//                Given Input: number = 1234
//
//        Expected Output: Reversed number = 4321


        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number: ");
        long n = sc.nextLong();

        long temp = n;
        long rev = 0;

        while(temp!=0){
            int r = (int) (temp % 10);
            rev = (rev * 10) + r;
            temp /= 10;
        }

        System.out.println("Reversed number = " + rev);

        sc.close();

    }
}
