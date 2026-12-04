package loops_questions;

import java.util.Scanner;

public class Q04_KeepAskingInput {
    public static void main(String[] args) {
        // Write a program that asks the user for an integer and keeps asking for input until the user enters a positive number using a do-while loop.

        Scanner sc = new Scanner(System.in);
        int n;

        do{
            System.out.print("Enter number: ");
            n = sc.nextInt();
        }while(n<=0);


        System.out.println("User entered a positive number: " + n);

    }
}
