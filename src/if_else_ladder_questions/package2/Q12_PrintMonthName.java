package if_else_ladder_questions.package2;

import java.util.Scanner;

public class Q12_PrintMonthName {
    public static void main(String[] args){
        //  Write a program to input month number and print month Name

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter month number (1-12): ");
        int n = sc.nextInt();
        String month = ""; // storing month name
        boolean isValidMonthRange = n>=1 && n<=12; // the entered number will be only valid if it falls between 1-12

        if(n==1){
            month = "January";
        } else if(n==2){
            month = "February";
        } else if(n==3){
            month = "March";
        } else if(n==4){
            month = "April";
        }  else if(n==5){
            month = "May";
        } else if(n==6){
            month = "June";
        } else if(n==7){
            month = "July";
        }  else if(n==8){
            month = "August";
        } else if(n==9){
            month = "September";
        } else if(n==10){
            month = "October";
        }  else if(n==11){
            month = "November";
        } else {
            month = "December";
        }

        if(isValidMonthRange){
            System.out.println("Month: " + month);
        } else{
            System.out.println("Invalid month number! Enter a valid month number (1-12).");
        }

    }
}
