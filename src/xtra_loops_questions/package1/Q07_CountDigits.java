package xtra_loops_questions.package1;

import java.util.Scanner;

public class Q07_CountDigits {
    public static void main(String[] args) {
        // Exercise 8: Count Digits
        //Practice Problem: Take an integer input from the user and count how many digits it has using a while loop.
        //
        //Exercise purpose: To practice stripping digits off a number with integer division, and to use a counter variable to track how many times the loop runs.
        //
        //Given Input: number = 12345
        //
        //Expected Output: Number of digits = 5

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number: ");
        int n = sc.nextInt();

        int temp = n;
        int count = 0;

        if(n==0){
            count = 1;
        } else{
            while(temp!=0){
                // Removing the last digit of the number on every iteration until it becomes 0
                temp/=10;  // example 1234: 123 12 1 0
                count++;
            }
        }

        System.out.println("Number of digits = " + count);


        sc.close();
    }
}
