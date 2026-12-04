package if_else_ladder_questions.package1;

import java.util.Scanner;

public class Q08_CheckAlphabet_Is_VowelOrConsonant {
    public static void main(String[] args) {
        // Write a program to input any alphabet and check whether it is vowel or consonant

        Scanner input = new Scanner(System.in);
        System.out.print("Enter exactly one alphabet letter: ");
        String str = input.nextLine();

        // first checks if the length of str is exactly one or not.
        // then if it is exactly one then it confirms whether the alphabet is a valid English letter.
        // then checks whether the given letter is vowel or consonant.

        if(str.length()==1){
            char ch = str.charAt(0);
            if((ch>='a' && ch<='z') || (ch>='A' && ch<='Z')){
                if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' || ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U'){
                    System.out.println(ch + " is vowel");
                } else{
                    System.out.println(ch + " is consonant");
                }
            } else{
                System.out.println(ch + " is not an alphabet");
            }
        } else if(str.isEmpty()){
            System.out.println("Input is empty! Enter exactly one alphabet");
        }else{
            System.out.println("Invalid length! Enter exactly one Alphabet.");
        }

    }
}
