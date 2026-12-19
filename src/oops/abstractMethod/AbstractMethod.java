package oops.abstractMethod;

abstract class Demo{
	int a = 20;
	void show(){
		System.out.println("This is show method");
	}
	abstract void display();
}

class ChildClass1 extends Demo{
	@Override
	void display() {
		System.out.println("This is ChildClass display method");
	}

}

public interface AbstractMethod {
	public static void main(String[] args) {
		// Abstract Method:
		// Method which do not have body, or we can say which is not defined, it is only declared
		// we can declare the abstract method using abstract.

		// Abstract Class:
		// Abstract method can be only created in the abstract class
		// we can create abstract class using the abstract keyword.

		//Note:
		// we cannot create the object of abstract class
		// We can create the child class to inherit the abstract method ,and we can override the abstract method in child class

		ChildClass1 obj = new ChildClass1();
		obj.display();
		obj.show();

	}
}