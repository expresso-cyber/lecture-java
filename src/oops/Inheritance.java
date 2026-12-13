package oops;

public class Inheritance {
	public static void main(String[] args) {

		// ******* Explanation - 1 ******** =>
		/**
		// * Inheritance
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
		 */

		// **** Explanation 2 ******** =>
		/**
		 * [
		// * Types of inheritance:
        // 1. Single-level: A -> B
        // 2. Multilevel: A -> B -> C
        // 3. Multiple: Multiple parents -> One child ( A,B,C -> D)
        //    Java does not support multiple inheritance
        //    through classes, but it supports interfaces.
        // 4. Hierarchical: A -> B, C, D (Single Parent -> Multiple Children)
        // 5. Hybrid: Combination of inheritance types,
        //    achievable using interfaces in Java.
		 * ]
		 */


		// **** Explanation 2 ******** =>
		/**
		 * {
		//  *  // INHERITANCE
        // Inheritance is an OOP concept in which a child class
        // acquires accessible fields and methods from a parent class.
        // It promotes code reusability and represents an IS-A relationship.

        // TYPES OF INHERITANCE IN JAVA
        // 1) Single Inheritance: One child class inherits from one parent.
        //    Example: A -> B

        // 2) Multilevel Inheritance: A class inherits from a child class
        //    in a chain of inheritance.
        //    Example: A -> B -> C
        //    Here, C inherits from B, and B inherits from A.

        // 3) Multiple Inheritance: One child class inherits from
        //    multiple parent classes.
        //    Example: A, B -> C
        //    Java does not support multiple inheritance using classes.
        //    However, a class can implement multiple interfaces.

        // 4) Hierarchical Inheritance: Multiple child classes inherit
        //    from the same parent class.
        //    Example: A -> B, C, D

        // 5) Hybrid Inheritance: A combination of two or more types
        //    of inheritance.
        //    In Java, it can be achieved using interfaces, but Java
        //    does not support multiple inheritance through classes.

        // DIAMOND PROBLEM
        // The diamond problem occurs when a class could inherit the
        // same method implementation from multiple parent classes,
        // creating ambiguity about which implementation to use.
        // Java avoids this problem by not allowing a class to extend
        // multiple classes.
        // If interfaces provide conflicting default methods, the class
        // must resolve the conflict, usually by overriding the method.
		 * }
		 */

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

	// Class B method will override the class A method (show()). This is called method overriding
	// METHOD OVERRIDING
    // Class B provides its own implementation of the show() method
    // inherited from class A.
    // @Override tells the compiler to verify that this method
    // correctly overrides an inherited method.
	void show(){
		System.out.println("Class B");
	}
}