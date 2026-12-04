package loops_questions;

import java.util.Scanner;

public class Q05_CheckNumberIsPrimeOrNot {
    public static void main(String[] args) {
        // Write a Java program to check whether the given number by the user is a prime number or not.
        // Prime Numbers: 2, 3, 5, 7, 11, 13, 17, 19, 23, and 29 are all prime
        // Not Prime (Composite): 4, 6, 8, 9, 10, and 15 are not prime.

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        boolean isPrime= true;

        if(n==1){
            isPrime = false;
        }

        if(n<=0){
            System.out.println("enter number greater then 0");
        }

        if(n>0){
            // loop from 2 to n-1 , to check whether the number after 1 and before self (n) can completely divide
            for(int i = 2; i<=n-1; i++){
                if(n%i==0){
                    isPrime = false;
                    break;
                }
            }

            // checking the number is prime or not.
            if(isPrime){
                System.out.println(n + " is prime number.");
            } else{
                System.out.println(n + " is not prime number.");
            }
        }



    }
}
