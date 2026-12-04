package if_else_ladder_questions.package3;

import java.util.Scanner;

public class Q28_ReverseFiveDigitNumber {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter a 5-digit positive integer: ");
		int num = sc.nextInt();

		if (num < 10000 || num > 99999) {
			System.out.println("Invalid input! Please enter a 5-digit positive number.");
		} else {
			int d1 = num % 10;
			int d2 = (num / 10) % 10;
			int d3 = (num / 100) % 10;
			int d4 = (num / 1000) % 10;
			int d5 = num / 10000;

			int reversed = (d1 * 10000) + (d2 * 1000) + (d3 * 100) + (d4 * 10) + d5;
			System.out.println("Reversed number: " + reversed);

			if (num == reversed) {
				System.out.println("Original and reversed numbers are the same.");
			} else {
				System.out.println("Original and reversed numbers are different.");
			}
		}

		sc.close();
	}
}