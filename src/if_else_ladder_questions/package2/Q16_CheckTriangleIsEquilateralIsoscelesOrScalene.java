package if_else_ladder_questions.package2;

import java.util.Scanner;

public class Q16_CheckTriangleIsEquilateralIsoscelesOrScalene {
    public static void main(String[] args){
        //  Write a program to check whether the triangle is equilateral, isosceles or scalene triangle

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first value: ");
        int v1 = sc.nextInt();

        System.out.print("Enter second value: ");
        int v2 = sc.nextInt();

        System.out.print("Enter third value: ");
        int v3 = sc.nextInt();

        boolean isValidTriangle = v1+v2>v3 && v2+v3>v1 && v3+v1>v2;

        if(isValidTriangle){
            if(v1==v2 && v2==v3){
                System.out.println("Equilateral triangle.");
            } else if(v1==v2 || v2==v3 || v3==v1){
                System.out.println("Isosceles Triangle.");
            } else{
                System.out.println("Scalene triangle");
            }
        } else{
            System.out.println("This is not a valid Triangle");
        }


        sc.close();


    }
}
