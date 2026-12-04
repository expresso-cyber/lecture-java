package if_else_questions;

import java.util.Scanner;

public class Q08_AttendanceEligibility {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Number of classes held: ");
		double held = sc.nextDouble();

		System.out.print("Number of classes attended: ");
		double attended = sc.nextDouble();

		double percentage = (attended / held) * 100;
		System.out.println("Percentage of classes attended: " + percentage + "%");

		if (percentage >= 75) {
			System.out.println("Allowed to sit in the exam.");
		} else {
			System.out.println("Not allowed to sit in the exam.");
		}

		sc.close();
	}
}
