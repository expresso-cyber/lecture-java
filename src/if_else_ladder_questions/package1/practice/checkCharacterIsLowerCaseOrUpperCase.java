package if_else_ladder_questions.package1.practice;

import java.util.Scanner;

public class checkCharacterIsLowerCaseOrUpperCase {
    public static void main(String[] args) {
        //Write a program to determine whether one character is an uppercase or lowercase English alphabet.
        // Validation: Accept exactly one character. Distinguish uppercase and lowercase letters, and reject empty, multiple-character, digit, or symbol input with a suitable message.

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter exactly one character: ");
        String str = sc.nextLine();

        if(str.isBlank()){
            System.out.println("Input is empty! Enter exactly one character.");
        } else if(str.length()!=1){
            System.out.println("Invalid character length! Enter exactly one character.");
        } else{
            char ch = str.charAt(0);

            if(ch>='A' && ch<='Z'){
                System.out.println(ch + " is uppercase character.");
            } else if(ch>='a' && ch<='z'){
                System.out.println(ch + " is lowercase character.");
            } else{
                System.out.println(ch+ " is not an alphabet.");
            }
        }

        sc.close();
    }
}
