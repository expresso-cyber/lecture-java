package arrays_questions;

import java.util.Scanner;

public class Q04_FindPrimeNumInArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of the array: ");
        int num = sc.nextInt();

        int n[] = new int[num];

        for(int i=0; i<num; i++){
            System.out.print("Enter number of Index[" + i + "]: ");
            n[i] = sc.nextInt();
        }

        int len = n.length;

        for(int i=0;i<len; i++){
            int factors = 0;

            // check the loop from 1 to the current number n[i]
            // and count increase count by 1 , when the condition is true (i.e , number is divisble in range)
            for(int j=1; j<=n[i];j++){
                // checking whether the number is completely divisible , if yes then increase the counter by 1
                if(n[i]%j==0){
                    factors++;
                }
            }

            // Any number is prime if it has only 2 divisor , first is 1 and second is the number itself
            if(factors==2){
                System.out.println(n[i] + " is a prime number");
            } else{
                System.out.println(n[i] + " is not a prime number");
            }
        }

        sc.close();

    }
}
