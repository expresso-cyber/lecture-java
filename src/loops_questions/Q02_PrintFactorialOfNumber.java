package loops_questions;

import java.util.Scanner;

public class Q02_PrintFactorialOfNumber {
    public static void main(String[] args) {
        // Create a program that prints the factorial of a number entered by the user using a while loop.

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        long n = sc.nextLong();

        if(n<0){
            System.out.println("Enter Positive number.");
        } else{
            long fNum = 1;
            while(n>0){ // 7
                fNum *= n; // 7 42 210 840 2520 5040
                n--;
            }
            System.out.println(fNum);
        }


        sc.close();

    }
}
