package if_else_ladder_questions.package2;

import java.util.Scanner;

public class Q15_TriangleIsValidOrNotWithSides {
    public static void main(String[] args){
        // Write a program to input all sides of a triangle and check whether triangle is valid or not

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value of first side: ");
        int s1 = sc.nextInt();

        System.out.print("Enter value of second side: ");
        int s2 = sc.nextInt();

        System.out.print("Enter value of third side: ");
        int s3 = sc.nextInt();

        boolean isValidTriangle = s1+s2>s3 && s2+s3>s1 && s3+s1>s2;

        if(isValidTriangle){
            System.out.println("This is a valid Triangle.");
        } else{
            System.out.println("This is not a valid Triangle.");
        }

        sc.close();

    }



}
