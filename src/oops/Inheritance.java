package oops;

public class Inheritance {
	public static void main(String[] args) {
		// Inheritance
		// inherit properties from another class
		// One class inherit properties of another class

		// There are 5 types of inheritance in java
		// 1) Single-Level Inheritance (A->B)

		// 2) Multi-Level Inheritance ( child derived data from parent, and parent derived data from grandparent) Example: A->B->C

		// 3) Multiple Inheritance ( Multiple parent single child ) ( A,B,C-> D)
		// Note: We cannot extend multiple Parent class into single child class in java. But we can extend it using interface
		// Ambiguity problem / Diamond problem => if two parents have same method then it will throw error during compile time

		// 4) Hierarchical Inheritance: One parent and multiple child. Example (A - B,C,D)

		// 5) Combination of more than one inheritance is called.

		B b = new B();
		b.show();
	}
}

class A{
	int a;
	int b;

	void show(){
		System.out.println("Class A");
	}
}

class B extends A {
	int c;
	int d;

	// Class B method will overwrite the class A method (show()). This is called method overriding
	void show(){
		System.out.println("Class B");
	}
}