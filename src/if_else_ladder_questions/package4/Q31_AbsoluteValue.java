package if_else_ladder_questions.package4;

import java.util.Scanner;

public class Q31_AbsoluteValue {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter Number:");
		int n = sc.nextInt();

		if(n<0){
			n = -n;
		}

		System.out.println("Absolute value = " + n );

		sc.close();
	}
}