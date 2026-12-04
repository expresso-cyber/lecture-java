package if_else_ladder_questions.package2;

import java.util.Scanner;

public class Q14_TriangleIsValidOrNotWithAngle {
    public static void main(String[] args){
        //  Write a program to input angles of a triangle and check whether triangle is valid or not

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first angle: ");
        double a1 = sc.nextInt();

        System.out.print("Enter second angle: ");
        double a2 = sc.nextInt();

        System.out.print("Enter third angle: ");
        double a3 = sc.nextInt();

        boolean isTriangle = a1+a2+a3==180;

        if(a1>0 && a2>0 && a3>0){
            if (isTriangle){
                System.out.println("This is triangle");
            } else{
                System.out.println("This is not triangle");
            }
        } else{
            System.out.println("Invalid angle mentioned! Angle cannot be negative or zero.");
        }

        sc.close();

    }
}
