package loops_questions;

public class Q03_SumOfAllNumbersDivisible {
    public static void main(String[] args) {
        // Write a Java program that finds the sum of all numbers divisible by 3 or 5 below 1000 using a loop.

        int limit = 999; // limit is 999 as under 1000 means <1000
        int sum = 0; // sum variable for addition of all values which are divisible by 3 and 5

        for(int i=1; i<=limit;i++){
            if(i%3==0 || i%5==0){
                sum+=i;
            }
        }

        System.out.println("Sum of all numbers divisible by 3 or 5 is: " + sum);
    }
}
