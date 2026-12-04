package xtra_loops_questions.package1;

import java.util.Scanner;

public class Q05_PrintMultiplicationTable {
    public static void main(String[] args) {
        // Exercise 6: Multiplication Table
        //Practice Problem: Write a program that asks the user for an integer N and prints its multiplication table up to 10.
        //Exercise purpose: To practice reading user input with Scanner and using that input as a fixed value inside a loop.
        //Given Input: N = 7
        //Expected Output:
        //7 x 1 = 7
        //7 x 2 = 14
        //...
        //7 x 10 = 70

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();

        for(int i=1;i<=10;i++){
            System.out.println(n + " x " + i + " = " + (n*i));
        }

        sc.close();
    }
}
