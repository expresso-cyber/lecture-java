package if_else_ladder_questions.package3;

import java.util.Scanner;

public class Q29_YoungestOfThree {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter age of Ram: ");
		int ram = sc.nextInt();

		System.out.print("Enter age of Shyam: ");
		int shyam = sc.nextInt();

		System.out.print("Enter age of Ajay: ");
		int ajay = sc.nextInt();

		if (ram == shyam && shyam == ajay) {
			System.out.println("Ram, Shyam, and Ajay are all tied for youngest.");
		} else if (ram == shyam && ram < ajay) {
			System.out.println("Ram and Shyam are tied for youngest.");
		} else if (ram == ajay && ram < shyam) {
			System.out.println("Ram and Ajay are tied for youngest.");
		} else if (shyam == ajay && shyam < ram) {
			System.out.println("Shyam and Ajay are tied for youngest.");
		} else if (ram < shyam && ram < ajay) {
			System.out.println("Ram is youngest.");
		} else if (shyam < ram && shyam < ajay) {
			System.out.println("Shyam is youngest.");
		} else {
			System.out.println("Ajay is youngest.");
		}

		sc.close();
	}
}