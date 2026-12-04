package loops_questions;

public class Q01_PrintAllEvenNumbers {
    public static void main(String[] args) {
        // Write a Java program to print all even numbers from 1 to 100 using a for loop.

        System.out.println("-------------------Method 1---------------------");
        // method 1: using the second variable i and then checking the remainder of i using modulo operator
        int num=100;
        for(int i=1; i<=num; i++){
            if(i%2==0){
//                System.out.println(i);
            }
        }

        System.out.println("-------------------Method 2---------------------");
        // method 2 without using second variable and without using modulo operator ( using math calculation )
        for(int n=1; n<=100; n++){
            if((n/2*2)==n){
//                System.out.println(n);
            }
        }

        System.out.println("-------------------Method 3---------------------");
        // method 3 without using the if condition, using only for loop
        for(int i=2; i<=100; i+=2){
            System.out.println(i);
        }
    }
}
