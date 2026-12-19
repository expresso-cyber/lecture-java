package oops.abstractMethod;

class Demo1{
	int a = 10;

	void display(){
		System.out.println("This is parent Class");
	}

	Demo1(int a){
		this.a = a;
	}
}

class ChildClass extends Demo1{
	int a = 20;

	ChildClass(){
		super(23);
		System.out.println(super.a);
	}

	void show(int a){
		this.a = a;
	}

	void display(){
		super.display();
		System.out.println("This is child class");
	}
}


public class ConstructorMethod {
	public static void main(String[] args) {

		// constructor:
		// 1) constructor is a method, 2) constructor method name is same as class name,
		// 3) It doesn't have a return type

		// Q) How constructor is called?
		// => When we create the object of the class then constructor is called automatically

		// Q) What is default constructor?
		// => Default constructor of the class is without the parameter.
		// We can add parameter in the constructor. But when we inherit the parent class to childClass
		// then it gives error, to resolve it we can use super(parameter value) constructor inside child constructor.

		// We can overload the constructor, but we cannot override the constructor.
		// We use this keyword to access the data members and member function within the same class.

		// Note:
		// super keyword:
		// super keyword points to the parent class data members and member functions

		// Object class is the parent of all class in java, so whenever we create a object all the methods of this class can be called with teh help of super keyword

		// Interface:
		// Interface provide 100% abstraction, whereas abstract class provide up to 100% abstraction
		// We write interface using the interface keyword, in abstract class we use abstract keyword
		// By default the data members ( variables ) of the interface is set to public static final, but in abstract class we have to explicitly provide abstract keyword to its method
		// By default the member functions ( methods ) of the interface has public abstract non-access modifier
		// We can inherit inheritance using implements keyword , whereas in class we use extends keyword to inherit from the parent class

		ChildClass cc = new ChildClass();


	}
}