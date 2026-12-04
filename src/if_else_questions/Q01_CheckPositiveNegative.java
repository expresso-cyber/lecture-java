package if_else_questions;

import java.util.Scanner;

public class Q01_CheckPositiveNegative {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number: ");
		long n = sc.nextLong();
		String text = "";

		if(n==0){
			text = "Number is Zero";
		} else if(n<0){
			text = n + " is Negative.";
		} else{
			text = n + " is Positive.";
		}

		System.out.println(text);
	}
}
