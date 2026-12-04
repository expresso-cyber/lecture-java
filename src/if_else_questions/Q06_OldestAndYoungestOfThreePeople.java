package if_else_questions;

import java.util.Scanner;

public class Q06_OldestAndYoungestOfThreePeople {
	public static void main(String[] args) {
		// Take input of the ages of 3 people from the user and determine the oldest and youngest among them.
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter age of person 1: ");
		int age1 = sc.nextInt();

		System.out.print("Enter age of person 2: ");
		int age2 = sc.nextInt();

		System.out.print("Enter age of person 3: ");
		int age3 = sc.nextInt();

		int oldestAge = age1;
		if (age2 > oldestAge) {
			oldestAge = age2;
		}
		if (age3 > oldestAge) {
			oldestAge = age3;
		}

		int youngestAge = age1;
		if (age2 < youngestAge) {
			youngestAge = age2;
		}
		if (age3 < youngestAge) {
			youngestAge = age3;
		}

		System.out.println("Oldest age: " + oldestAge);
		System.out.println("Youngest age: " + youngestAge);

		sc.close();
	}
}
