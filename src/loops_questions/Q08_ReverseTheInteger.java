package loops_questions;

import java.util.Scanner;

public class Q08_ReverseTheInteger {
    public static void main(String[] args) {
        // Using a for loop, write a program to reverse the digits of an integer
        // entered by the user (e.g., reverse of 12345 should be 54321).

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number: ");
        int n = sc.nextInt();
        int copyNum = n;
        int rev = 0;

        for(; n != 0; n/=10){
            int r = n%10;
            rev = rev * 10 + r; // let say n = 1234, 4, 43, 432, 4321
        }

        System.out.println("Reverse of given number " + copyNum + " is " + rev);

    }
}
