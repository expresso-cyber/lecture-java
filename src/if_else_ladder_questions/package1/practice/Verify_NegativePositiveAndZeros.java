package if_else_ladder_questions.package1.practice;

import java.util.Scanner;

public class Verify_NegativePositiveAndZeros {
    public static void main(String[] args) {
        // Write a program to check whether an integer entered by the user is positive, negative, or zero.
        // Validation: Zero must be classified separately.

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if(num>0){
            System.out.println(num + " is a +ve number.");
        } else if(num==0){
            System.out.println("The Number is zero");
        } else{
            System.out.println(num + " is a -ve number");
        }
    }
}
