package if_else_ladder_questions.package1.practice;

import java.util.Scanner;

public class checkCharacterIsAlphabetDigitOrSpecialCharacter {
    public static void main(String[] args) {
        // Write a program to classify one character entered by the user as an alphabet, digit, or special character.
        // Validation: Accept exactly one character. Reject empty or multiple-character input. Spaces and punctuation count as special characters under this exercise's classification.

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter exactly one character: ");
        String str = sc.nextLine();

        if(str.isBlank()){
            System.out.println("Input is Empty! Enter exactly one character.");
        } else if(str.length()!=1){
            System.out.println("Invalid length! Enter exactly one character");
        } else{
            char ch = str.charAt(0);
            if((ch>='a' && ch<='z') || (ch>='A' && ch<='Z')){
                System.out.println(ch + " is an alphabet.");
            } else if(ch>='0' && ch<='9'){
                System.out.println(ch + " is an digit.");
            } else{
                System.out.println(ch + " is a special character.");
            }
        }
    }
}
