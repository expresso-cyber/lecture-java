package if_else_ladder_questions.package1;

import java.util.Scanner;

public class Q09_CheckCharacter_is_Alphabet_DigitOrSpecialCharacter {
    public static void main(String[] args) {
        // Write a program to input any character and check whether it is alphabet, digit or special character
        Scanner input = new Scanner(System.in);

        System.out.print("Enter exactly one character: ");
        String str = input.nextLine();

        // Checks the lengths first to prevent errors, then checks if it is alphabet or digit.
        // If it isn't an alphabet letter or a number digit, it must be a special character.

        if(str.length()==1){ // if input length is exactly one then , check whether the given input is alphabet, digit or a special character
            char ch = str.charAt(0); // storing only the first character
            if((ch>='a' && ch<='z')||(ch>='A' && ch<='Z')){
                System.out.println(ch + " is an alphabet");
            } else if(ch>='0' && ch<='9'){
                System.out.println(ch + " is a digit");
            } else{
                System.out.println(ch + " is a Special character");
            }
        } else if(str.isEmpty()){ // handles the empty input error
            System.out.println("Input is empty! Enter exactly one character.");
        }else{ // if user enters input more than length 1 or less than or an empty input then display the below message
            System.out.println("Enter exactly one character.");
        }

        input.close();

    }
}
