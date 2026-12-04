package xtra_loops_questions.package1;

import java.util.Scanner;

public class Q08_SumOfDigits {
    public static void main(String[] args) {
        // Exercise 9: Sum of Digits
        //Practice Problem: Take an integer input and calculate the sum of its digits (for example, if the input is 345, the sum is 3 + 4 + 5 = 12).
        //
        //Exercise purpose: To combine the modulus and division operators to extract and accumulate individual digits of a number.
        //
        //Given Input: number = 345
        //
        //Expected Output: Sum of digits = 12

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number: ");
        long input = sc.nextLong();

        long temp = Math.abs(input);
        int total = 0;


        while(temp!=0){
            int r = (int) (temp % 10);
            total += r;
            temp /= 10;
        }

        System.out.println("Sum of digits = " + total);

        sc.close();
    }
}
