package oops.abstractMethod;

import java.util.Scanner;

abstract class Calc{
	int a;
	int b;

	void getInput(){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number 1: ");
		a = sc.nextInt();
		System.out.print("Enter Number 2: ");
		b = sc.nextInt();
	}

	abstract void getOutput();
}

class Add extends Calc{
	@Override
	void getOutput(){
		System.out.println("==> Addition: " + (a+b) + '\n');
	}
}

class Sub extends Calc{
	@Override
	void getOutput(){
		System.out.println("==> Subtraction: " + (a-b) + '\n');
	}
}

class Mul extends Calc{
	@Override
	void getOutput(){
		System.out.println("==> Multiplication: " + (a*b) + '\n');
	}
}

public class AbstractCalc {
	public static void main(String[] args) {

		Add add = new Add();
		add.getInput();
		add.getOutput();

		Sub sub = new Sub();
		sub.getInput();
		sub.getOutput();

		Mul mul = new Mul();
		mul.getInput();
		mul.getOutput();

	}
}