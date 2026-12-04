package if_else_ladder_questions.package1.practice;

import java.util.Scanner;

public class checkEvenAndOdd {
    public static void main(String[] args) {
        // Write a program to determine whether an integer entered by the user is even or odd.
        // Validation: Check that zero and negative integers are handled correctly

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int num = sc.nextInt();

        if(num%2==0){
            if(num>0 || num==0){
                System.out.println(num + " is Even Number.");
            } else {
                System.out.println(num + " is Negative (-ve) Even Number.");
            }
        } else{
            if(num>0){
                System.out.println(num + " is Odd Number.");
            } else{
                System.out.println(num + " is Negative Odd Number.");
            }

        }
    }
}
