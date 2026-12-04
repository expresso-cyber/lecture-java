package loops_questions;

public class Q07_CheckNumberIsPalindromeOrNot {
    public static void main(String[] args) {
        // Write a program that checks if a number is a palindrome using a while loop.

        int n = 121;
        int temp = n;
        int rev = 0;

        while(temp>0){
            int r = temp % 10; // 1 2 1
            rev = (rev*10)+r; // 0+1=1, 10+2=12, 120+1=121
            temp /= 10; // 12 1
        }

        if(rev==n){
            System.out.println(n + " is Palindrome.");
        } else{
            System.out.println(n + " is not a Palindrome");
        }
    }
}
