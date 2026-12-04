package if_else_questions;

import java.util.Scanner;

public class Q07_BasicArithmetic {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Input first number: ");
		int n1 = sc.nextInt();

		System.out.print("Input second number: ");
		int n2 = sc.nextInt();

		System.out.println(n1 + " + " + n2 + " = " + (n1 + n2));
		System.out.println(n1 + " - " + n2 + " = " + (n1 - n2));
		System.out.println(n1 + " x " + n2 + " = " + (n1 * n2));

		if (n2 != 0) {
			System.out.println(n1 + " / " + n2 + " = " + (n1 / n2));
			System.out.println(n1 + " % " + n2 + " = " + (n1 % n2));
		} else {
			System.out.println("Undefined value for division and remainder as number cannot be divided or find remainder with 0");
		}

		sc.close();
	}
}
