package if_else_ladder_questions.package2;

import java.util.Scanner;

public class Q11_PrintWeekDay {
    public static void main(String[] args) {
        // Write a program to input week number and print week day

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Week number: ");
        int n = sc.nextInt();
        String day = "";
        boolean validWeekRange = n >= 1 && n <= 7;

        if (n == 1) {
            day = "Monday";
        } else if (n == 2) {
            day = "Tuesday";
        } else if (n == 3) {
            day = "Wednesday";
        } else if (n == 4) {
            day = "Thursday";
        } else if (n == 5) {
            day = "Friday";
        } else if (n == 6) {
            day = "Saturday";
        } else {
            day = "Sunday";
        }


        if (validWeekRange) {
            System.out.print("Day: " + day);
        } else {
            System.out.println("Invalid week number! Enter a valid week number from (1-7).");
        }

    }
}
