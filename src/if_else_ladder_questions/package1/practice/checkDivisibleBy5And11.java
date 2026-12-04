package if_else_ladder_questions.package1.practice;

import java.util.Scanner;

public class checkDivisibleBy5And11 {
    public static void main(String[] args) {
        // Write a program to check whether an integer is divisible by both 5 and 11.
        // Validation: Both divisibility conditions must be satisfied.

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        boolean isDivisible = false;

        if(num%5==0 && num%11==0){
            isDivisible = true;
        }

        if(isDivisible){
            System.out.println(num + " is divisible by both 5 and 11.");
        } else{
            System.out.println(num + " is not divisible by both.");
        }
    }
}
