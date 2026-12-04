package xtra_loops_questions.package1;

import java.util.Scanner;

public class Q10_CheckPrimeNumber {
    public static void main(String[] args) {
//        Exercise 11: Prime Number Check
//        Practice Problem: Write a program that determines whether a given number is prime or not.
//
//        Exercise purpose: To practice looping with a conditional check, and to learn how limiting the loop range up to the square root of a number makes the check more efficient.
//
//        Given Input: number = 29
//
//        Expected Output: 29 is a prime number

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number: ");
        int n = sc.nextInt();

        if(n<=1){
            System.out.println(n + " is not a prime number.");
            sc.close();
            return;
        } else{
            boolean isPrime = true;

            for(int i=2; i*i<=n; i++){
                if(n % i == 0){
                    isPrime = false;
                    break;
                }
            }

            if(isPrime){
                System.out.println(n + " is a prime number");
            } else{
                System.out.println(n + " is not a prime number");
            }
        }

        sc.close();
    }
}
