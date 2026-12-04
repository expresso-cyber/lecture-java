package if_else_ladder_questions.package1.practice;

import java.util.Scanner;

public class MaximumOfThreeNumbers {
    public static void main(String[] args) {
        // Write a program to find the maximum among three integers entered by the user.
        // Validation: Handle cases where two or all three numbers are equal.

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter num1: ");
        int n1 = sc.nextInt();

        System.out.print("Enter num2: ");
        int n2 = sc.nextInt();

        System.out.print("Enter num3: ");
        int n3 = sc.nextInt();

        int max = 0;

        if((n1==n2 && n2==n3)){
            System.out.println("All three numbers are equal.");
        } else if(n1==n2 || n2 == n3 || n3==n1){
            System.out.println("Two numbers are equal.");
        }

        if(n1>=n2 && n1>=n3){
            max = n1;
        } else if(n2>=n1 && n2>=n3){
            max = n2;
        } else{
            max = n3;
        }

        System.out.println(max + " is maximum");
    }
}
