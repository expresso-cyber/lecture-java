package if_else_ladder_questions.package3;

import java.util.Scanner;

public class Q25_StudentDivision {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter marks for 5 subjects (out of 100): ");
		double m1 = sc.nextDouble();
		double m2 = sc.nextDouble();
		double m3 = sc.nextDouble();
		double m4 = sc.nextDouble();
		double m5 = sc.nextDouble();

		if (m1 < 0 || m1 > 100 || m2 < 0 || m2 > 100 || m3 < 0 || m3 > 100 ||
				m4 < 0 || m4 > 100 || m5 < 0 || m5 > 100) {
			System.out.println("Invalid marks! All marks must be between 0 and 100.");
		} else {
			double percentage = (m1 + m2 + m3 + m4 + m5) / 5.0;
			System.out.println("Percentage: " + percentage + "%");

			if (percentage >= 60) {
				System.out.println("Division A");
			} else if (percentage >= 50) {
				System.out.println("Division B");
			} else if (percentage >= 40) {
				System.out.println("Division C");
			} else {
				System.out.println("Fail");
			}
		}

		sc.close();
	}
}