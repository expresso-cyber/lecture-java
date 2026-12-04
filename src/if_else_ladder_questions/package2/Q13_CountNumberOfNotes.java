package if_else_ladder_questions.package2;

import java.util.Scanner;

public class Q13_CountNumberOfNotes {
    public static void main(String[] args){
        // Write a program to count total number of notes in given amount

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total amount: ");
        int money = sc.nextInt();

        System.out.print("Enter what amount each currency note contains: ");
        int amountPerNote = sc.nextInt();

        if(!(amountPerNote>=0 && amountPerNote%5==0)){
            System.out.println("Amount per note should be divisible of 5 and greater than 0.");
        } else {
            if (money >= 0) {
                int numberOfNotes = money / amountPerNote;

                System.out.println("Total notes are: " + numberOfNotes);

                int remainingChange = money % amountPerNote;
                if (remainingChange != 0) {
                    System.out.println("Remaining amount is " + remainingChange);
                }
            } else {
                System.out.println("Invalid amount! Amount must be greater than or equal 0 and amount per not should be greater than 0");
            }
        }

        sc.close();



    }
}
