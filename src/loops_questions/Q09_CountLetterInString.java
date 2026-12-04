package loops_questions;

import java.util.Locale;

public class Q09_CountLetterInString {
    public static void main(String[] args) {
        // Create a program that counts how many times the letter "a" appears
        // in a given string, using a loop.

        String str = "We are encouraging you. And you go ahead.".toLowerCase();
        int count = 0;


        for(int i = 0; i<=str.length()-1; i++){
            if(str.charAt(i)=='a'){
                count++;
            }
        }
        System.out.println("Number of letter a is " + count);



    }
}
