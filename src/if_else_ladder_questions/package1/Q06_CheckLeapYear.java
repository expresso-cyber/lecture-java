package if_else_ladder_questions.package1;

public class Q06_CheckLeapYear {
    public static void main(String[] args){
        // Write a program to check whether a year is leap year or not

        int year = 1900;

        // Divisible by 4 makes it a leap year, but century years (divisible by 100) are skipped.
        // Exception: Century years divisible by 400 are kept as leap years.
        if((year%4==0 && year%100!=0) || (year%400==0)){
            System.out.println(year + " is leap year.");
        } else{
            System.out.println(year + " is not leap year.");
        }
    }
}
