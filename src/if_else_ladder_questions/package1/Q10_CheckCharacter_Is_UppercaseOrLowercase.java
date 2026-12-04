package if_else_ladder_questions.package1;

import java.util.Scanner;

public class Q10_CheckCharacter_Is_UppercaseOrLowercase {
    public static void main(String[] args) {
        // Write a program to check whether a character is uppercase or lowercase alphabet

        Scanner input = new Scanner(System.in);
        System.out.print("Enter exactly one character: ");
        String str = input.nextLine();

        if(str.length()==1){
            char ch = str.charAt(0);

            if(ch>='A' && ch<='Z'){
                System.out.println(ch + " is uppercase character.");
            } else if(ch>='a' && ch<='z'){
                System.out.println(ch + " is lowercase character.");
            } else{
                System.out.println("The character is not an alphabet.");
            }
        } else if(str.isEmpty()) {
            System.out.println("Input is empty! Enter exactly one character.");
        } else{
            System.out.println("Invalid character length! Enter exactly one character.");
        }

        input.close();
    }
}
