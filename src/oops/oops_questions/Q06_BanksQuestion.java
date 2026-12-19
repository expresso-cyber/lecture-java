package oops.oops_questions;

public class Q06_BanksQuestion {
	public static void main(String[] args) {
		/*
		* Create an abstract class 'Bank' with an abstract method 'getBalance'.
		* $100, $150 and $200 are deposited in banks A, B and C respectively.
		* 'BankA', 'BankB' and 'BankC' are subclasses of class 'Bank',
		* each having a method named 'getBalance'. Call this method by creating an object
		*  of each of the three classes.
		* */

		BankA bankA = new BankA();
		System.out.println("Bank A: " + bankA.getBalance());

		BankB bankB = new BankB();
		System.out.println("Bank B: " + bankB.getBalance());

		BankC bankC = new BankC();
		System.out.println("Bank C: " + bankC.getBalance());

	}
}

abstract class Bank{
	int balance;
	abstract int getBalance();
}

class BankA extends Bank{
	@Override
	int getBalance(){
		balance = 100;
		return balance;
	}
}

class BankB extends Bank{
	@Override
	int getBalance(){
		balance = 150;
		return balance;
	}
}

class BankC extends Bank {
	@Override
	int getBalance(){
		balance = 200;
		return balance;
	}
}
