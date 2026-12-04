package if_else_ladder_questions.package1.practice;

import java.util.Scanner;

public class MaximumOfTwoNumbers {
    public static void main(String[] args) {
        // Write a program to find the maximum between two integers entered by the user.
        // Validation: Handle the case where both numbers are equal.

        Scanner input = new Scanner(System.in);

        System.out.print("Enter Number1: ");
        int n1 = input.nextInt();

        System.out.print("Enter Number2: ");
        int n2 = input.nextInt();

        int max = n1;

        if(n1==n2) {
            System.out.println("Both numbers are equal. \nMaximum is: " + max);
        }else{
            if(n2>n1){
                max=n2;
            }
        }

        if(!(n1==n2)){
            System.out.println(max + " is maximum.");
        }

        input.close();
    }
}
