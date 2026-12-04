package if_else_questions;

import java.util.Scanner;

public class Q12_CircleAreaAndPerimeter {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Radius = ");
		double radius = sc.nextDouble();

		if (radius > 0) {
			double perimeter = 2 * Math.PI * radius; // formula for perimeter is 2*pi*r
			double area = Math.PI * Math.pow(radius,2); // formula for area is pi*r*r

			System.out.println("Perimeter is = " + perimeter);
			System.out.println("Area is = " + area);
		} else {
			System.out.println("Radius must be greater than 0");
		}

		sc.close();
	}
}