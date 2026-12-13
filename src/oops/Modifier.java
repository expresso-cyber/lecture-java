package oops;

public class Modifier {
	static void main(String[] args) {
		// package: It is a collection of class and interface

		// Modifier
		// It is used to define which properties should have what access

		// Types of modifier
		// (1) Access Modifier
		// Public : Accessible from any package by just creating the object of the class
		// Private : Accessible from the same class only
		// default : It is accessible only from the same package. If demo1 has variable a and we don't set any access modifier ( public, private and protected ) by default it is set to default access modifier
		// and it is accessible only from the same package class, not from any other package

		// (2) Non-Access Modifier
		// 1) static: static members belong to the class, not individual objects, so you access them directly via ClassName.propertyName.
		//            Memory for static variables is allocated only once when the class is loaded into memory and is shared across all instances.
		//            A static method cannot directly access non-static variables/methods or use this and super keywords.
		// 2) Abstract:
		// 3) final: It is like a constant value, once the variable is declared + initialized using final keyword

		// Additional notes:
		// StackOverFlowError error occurs when same function calls itself, it repeatedly calls itself.

		PublicDemo.a = 20;
		System.out.println(PublicDemo.a);

//         PrivateDemo.b = 30;  // Error => java: b has private access in oops.PrivateDemo
		// We can set and get data of private properties of class using encapsulation ( with the help of getter and setter )
//		 PrivateDemo.setB(30);



	}
}

class PublicDemo {
	public static int a = 10;
}

class PrivateDemo{
	private static int b = 30;

	public static int getB() {
		return b;
	}

	public static void setB(int b) {
		PrivateDemo.b = b;
	}
}

