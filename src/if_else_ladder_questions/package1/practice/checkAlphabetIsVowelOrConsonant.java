package if_else_ladder_questions.package1.practice;

import java.util.Scanner;

public class checkAlphabetIsVowelOrConsonant {
    public static void main(String[] args) {
        // Write a program to accept an English alphabet and check whether it is a vowel or consonant.
        // Validation: Accept exactly one character. Handle uppercase and lowercase letters.
        // Reject digits, symbols, empty input, and multiple-character input.

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an English alphabet: ");
        String str = sc.nextLine().toLowerCase();

        if(str.isBlank()){
            System.out.println("Input is Blank! Enter exactly one alphabet.");
        } else if(str.length()!=1){
            System.out.println("Invalid Length! Enter exactly one alphabet");
        } else{
            char ch = str.charAt(0);
            if((ch>='a' && ch<='z')){
                if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                    System.out.println(ch + " is a vowel.");
                } else{
                    System.out.println(ch + " is a consonant.");
                }
            } else{
                System.out.println(ch + " is not a alphabet.");
            }
        }


    }
}
