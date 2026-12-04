package if_else_questions;

import java.util.Scanner;

public class Q03_NumberBetweenZeroAndOne {
	public static void main(String[] args) {
		// Question 3: Strictly Between 0 and 1
		// Write a Java program that accepts two double variables
		// and tests if both are strictly between 0 and 1, returning true if they are and false otherwise.

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter num1: " );
		double n1 = sc.nextDouble();

		System.out.print("Enter num2: " );
		double n2 = sc.nextDouble();

		boolean isBetween = (n1 > 0 && n1 < 1) && (n2 > 0 && n2 < 1);

		System.out.println(isBetween);

		sc.close();
	}
}
