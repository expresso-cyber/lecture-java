package if_else_ladder_questions.package1.practice;

import java.util.Scanner;

public class checkCharacterIsAlphabetOrNot {
    public static void main(String[] args) {
        // Write a program to check whether the character entered by the user is an English alphabet letter.
        // Validation: Accept exactly one character. Reject empty or multiple-character input. Digits and symbols should be reported as not alphabets.

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter character: ");
        String str = sc.nextLine();

        if(str.isEmpty()){
            System.out.println("Input is Empty!. Enter exactly one character.");
        } else if(str.length() != 1){
            System.out.println("Invalid Length!. Enter exactly one character.");
        } else{
            char ch = str.charAt(0);
            if((ch>='a' && ch<='z') || (ch>='A' && ch<='Z')){
                System.out.println(ch + " is an alphabet.");
            } else{
                System.out.println(ch + " is not an alphabet.");
            }
        }
    }
}
