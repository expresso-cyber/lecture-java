package if_else_questions;

import java.util.Scanner;

public class Q02_LargestOfThreeNumber {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int num = 3; // three numbers total
		int[] n = new int[num]; // the length of the n array is 3 for three input of number

		for(int i=0; i<num; i++){ // loop will run three time - 0,1,2 then exit from loop
			System.out.print("Enter Number " + (i+1) + " : ");
			n[i] = sc.nextInt();  // getting all the three number from user
		}

		int max = n[0];
		for(int i=1; i<num; i++){
			if(n[i] > max){
				max = n[i];
			}
		}

		System.out.println(max + " is the largest among three numbers");



	}
}
