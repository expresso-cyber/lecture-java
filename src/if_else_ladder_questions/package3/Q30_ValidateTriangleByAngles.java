package if_else_ladder_questions.package3;

import java.util.Scanner;

public class Q30_ValidateTriangleByAngles {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter three angles: ");
		double a = sc.nextDouble();
		double b = sc.nextDouble();
		double c = sc.nextDouble();

		boolean isValidTriangle = a > 0 && b > 0 && c > 0 && (a + b + c == 180);

		if (isValidTriangle) {
			System.out.println("Valid triangle.");
		} else {
			System.out.println("Invalid triangle.");
		}

		sc.close();
	}
}