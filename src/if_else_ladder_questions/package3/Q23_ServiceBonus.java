package if_else_ladder_questions.package3;

import java.util.Scanner;

public class Q23_ServiceBonus {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter current year: ");
		int currentYear = sc.nextInt();

		System.out.print("Enter joining year: ");
		int joiningYear = sc.nextInt();

		if (joiningYear > currentYear) {
			System.out.println("Invalid input: Joining year cannot be in the future.");
		} else {
			int serviceYears = currentYear - joiningYear;
			if (serviceYears > 3) {
				System.out.println("Years of service: " + serviceYears + " -> Bonus awarded: Rs. 2500");
			} else {
				System.out.println("Years of service: " + serviceYears + " -> No bonus applies.");
			}
		}

		sc.close();
	}
}