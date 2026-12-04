package if_else_ladder_questions.package3;

import java.util.Scanner;

public class Q24_GrossSalaryAlternative {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter basic salary: ");
		double basic = sc.nextDouble();

		double hra, da;

		if (basic < 1500) {
			hra = basic * 0.10;
			da = basic * 0.90;
		} else {
			hra = 500;
			da = basic * 0.98;
		}

		double gross = basic + hra + da;

		System.out.println("HRA: " + hra);
		System.out.println("DA: " + da);
		System.out.println("Gross Salary: " + gross);

		sc.close();
	}
}