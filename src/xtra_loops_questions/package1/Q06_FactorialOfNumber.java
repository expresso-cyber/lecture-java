package xtra_loops_questions.package1;

public class Q06_FactorialOfNumber {
    public static void main(String[] args) {
        // Exercise 7: Factorial Calculation
        // Practice Problem: Write a program that finds the factorial of a given number n (for example, 5! = 5 x 4 x 3 x 2 x 1).
        // Exercise purpose: To practice building a running product across loop iterations, and to understand why the accumulator must start at 1 rather than 0.
        // Given Input: n = 5
        // Expected Output: 5! = 120

        int n = 5;
        int fact = 1;

        if(n<0){
            System.out.println("Enter positive number.");
            return;
        }

        for(int i=1; i<=n ; i++){
            fact = fact * i;
        }

        System.out.print(n + "! = " + fact);
    }
}
