package if_else_ladder_questions.package3;

import java.util.Scanner;

public class Q26_DriverInsurance {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Marital status (married/unmarried): ");
		String status = sc.next();

		System.out.print("Gender (male/female): ");
		String gender = sc.next();

		System.out.print("Age: ");
		int age = sc.nextInt();

		if (status.equalsIgnoreCase("married") ||
				(status.equalsIgnoreCase("unmarried") && gender.equalsIgnoreCase("male") && age > 30) ||
				(status.equalsIgnoreCase("unmarried") && gender.equalsIgnoreCase("female") && age > 25)) {
			System.out.println("Driver qualifies for insurance.");
		} else {
			System.out.println("Driver does not qualify for insurance.");
		}

		sc.close();
	}
}