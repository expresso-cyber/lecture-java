package if_else_ladder_questions.package1;

import java.util.Scanner;

public class Q02_MaximumOfThreeNumbers {
    public static void main(String[] args){
        // Write a program to find maximum between three numbers

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number1: ");
        int n1 = sc.nextInt();

        System.out.print("Enter number2: ");
        int n2 = sc.nextInt();

        System.out.print("Enter number3: ");
        int n3 = sc.nextInt();

        int max = n1;

        if(n1==n2 && n2==n3){
            System.out.println("All values are same. \nMaximum is: " + max);
        } else {
            if(n2>max){
                max = n2;
            }
            if(n3>max){
                max = n3;
            }
            System.out.println("Maximum is " + max);
        }

        sc.close();

    }
}
