package if_else_ladder_questions.package1;

public class Q07_CheckCharacterIsAlphabetOrNot {
    public static void main(String[] args){
        //  Write a program to check whether a character is alphabet or not

        char c = 'a';

        // checks whether the character falls in range lowercase a-z or uppercase A-Z, if yes then it is a alphabet.
        if((c>='a' && c<='z') || (c>='A' && c<='Z')){
            System.out.println(c + " is a letter.");
        } else{
            System.out.println(c + " is not a letter.");
        }

    }
}
