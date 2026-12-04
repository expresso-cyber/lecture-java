package if_else_questions;

import java.util.Scanner;

public class Q04_EmployeeBonus {
	public static void main(String[] args) {
		// A company decided to give a bonus of 5% to an employee if their year of service is more than 5 years.
		// Ask the user for their salary and year of service, and print the net bonus amount.

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter your salary: ");
		double salary = sc.nextDouble();

		System.out.print("Enter years of service: ");
		int years = sc.nextInt();

		if (years > 5) {
			double bonus = salary * 0.05;
			System.out.println("Net bonus amount: " + bonus);
		} else {
			System.out.println("Net bonus amount: 0");
		}

		sc.close();
	}
}
