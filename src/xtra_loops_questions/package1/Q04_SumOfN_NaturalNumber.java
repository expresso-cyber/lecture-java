package xtra_loops_questions.package1;

public class Q04_SumOfN_NaturalNumber {
    public static void main(String[] args){
        // Exercise 5: Sum of Natural Numbers
        //Practice Problem: Write a program that calculates and prints the sum of the first 10 natural numbers (1 + 2 + … + 10).
        //Exercise purpose: To practice accumulating a value across loop iterations using a running total variable.
        //Given Input: (None)
        //Expected Output: Sum = 55

        int n = 10;
        int temp = n; // Preserving original number , by storing and doing operation on temp variable

        int total = 0; // to calculate total
        while(temp>0){
            total += temp;  // adding numbers - 10,9,8,7,6,5,4,3,2,1 to the total variable on by one
            temp--; // decrementing it by 1 so we can get every number from n to 1.
        }


        System.out.print("Sum of " + n + " Natural Numbers is " + total);
    }
}
