package if_else_ladder_questions.package1.practice;

import java.util.Scanner;

public class checkLeapYear {
    public static void main(String[] args) {
        // Write a program to check whether a year entered by the user is a leap year.
        // Validation: Reject years less than 1. Correctly handle century years, such as 1900 and 2000.

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter year: ");
        int year = sc.nextInt();

        if(year>=1){
            if((year%4==0 && year%100!=0) || year%400 == 0 ){
                System.out.println(year + " is a leap year.");
            } else{
                System.out.println(year + " is not a leap year.");
            }
        } else{
            System.out.println("Year cannot be zero or negative.");
        }
    }
}
