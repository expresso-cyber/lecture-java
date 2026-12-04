package xtra_loops_questions.package1;

public class Q02_ReverseCountDown {
    static void main(String[] args) {
        // Exercise 2: Reverse Countdown
        //Practice Problem: Write a program that prints numbers from 10 down to 1 using a while loop.
        //Exercise purpose: To practice using a while loop with a decrementing counter, and to understand how the loop condition is checked before each iteration.
        //Given Input: (None)
        //Expected Output: 10 9 8 7 6 5 4 3 2 1

        int i = 1;
        int n = 10;
        while(i<=n){
            System.out.print((n+1)-i + " ");
            i++;
        }
    }
}
