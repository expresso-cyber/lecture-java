package oops.oops_questions;

import java.util.Scanner;

public class Q01_AreaOfRectangle {
	// Write a program to print the area of a rectangle by creating a class named 'Area' having
	// two methods. First method named as 'setDim' takes length and breadth of rectangle as parameters
	// and the second method named as 'getArea' returns the area of the rectangle. Length and breadth
	// of rectangle are entered through keyboard.

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter length: ");
		int length = sc.nextInt();
		System.out.print("Enter breadth: ");
		int breadth = sc.nextInt();

		Area rect = new Area();
		rect.setDim(length,breadth);

		int area = rect.getArea();

		System.out.println("Area: " + area);

		sc.close();

	}
}

class Area{
	private int length;
	private int breadth;
	void setDim(int len, int b){
		this.length = len;
		this.breadth = b;
	}

	int getArea() {
		return length*breadth;
	}
}
