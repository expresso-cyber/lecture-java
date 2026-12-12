package oops;

public class fourPillars {
	public static void main(String[] args) {
		Pen yellowPen = new Pen();

//		yellowPen.write();
		yellowPen.penColor = "yellow & white";
		yellowPen.inkColor = "yellow";

        yellowPen.write();

		Pen greenPen = new Pen();
		greenPen.penColor = "green & white";
		greenPen.inkColor = "green";

        greenPen.write();

		// ==========================================
		// Four Pillars of OOP
		// ==========================================

		// 1) Encapsulation => Wrapping data members and member functions in a single unit (i.e., class).
		// - Java has 4 access modifiers for class properties: public, private, protected, and default.
		// - Relies on data hiding: keeping variables private and accessing/updating them safely via public getters and setters.
		// - 'this' keyword is used for pointing to the current class data members.

		// 2) Abstraction => Hiding unnecessary implementation processes from the user and showing only necessary information.
		// - We can implement Abstraction in Java using an abstract class and an interface.
		// - Abstract classes achieve partial abstraction (0–100%, can have both abstract and concrete methods).
		// - Interfaces achieve full abstraction (100%, aside from default and static methods in Java 8+).

		// 3) Polymorphism => One entity can perform multiple tasks.
		// Two types of polymorphism:
		// a) Compile-time polymorphism:
		//    => Method overloading -> Methods with the same name, but a different number of parameters,
		//       different data types of parameters, or a different sequence/order of parameter data types.
		//       (Note: Changing only the return type does not count as overloading).
		//    => Method overloading is an example of compile-time polymorphism.
		// b) Runtime polymorphism:
		//    => Method overriding -> Requires inheritance (parent-child relationship) and keeps the exact same
		//       method name and parameter list as the parent class.
		//    => Method overriding is an example of runtime polymorphism.

		// 4) Inheritance => A mechanism where one class (child / subclass) acquires the properties and behaviors
		//    (fields and methods) of another class (parent / superclass) using the 'extends' keyword.
		// - Promotes code reusability and establishes an "IS-A" relationship (e.g., a Student is a Person).

		// ==========================================
		// Note on 'static' Keyword:
		// ==========================================
		// - We don't have to create a new object for class properties marked static (e.g., static int a;);
		//   access them directly via ClassName.propertyName.
		// - Static property memory allocation is done only one time when the class is loaded into memory and is shared across all instances.
		// - A static method cannot directly access non-static variables/methods or use 'this' and 'super'.

		Person p = new Person();

		p.setFirstName("Roshan");
		p.setLastName("Rai");
		p.setGender('M');
		p.setAge(22);
		p.setAddress("Borivali [W]");

		System.out.println(p.getFirstName());
		System.out.println(p.getLastName());
		System.out.println(p.getGender());
		System.out.println(p.getAge());
		System.out.println(p.getAddress());
	}
}

class Pen {
	String penColor;
	String inkColor;

	void write() {
		System.out.println("I am writing with " + penColor + " pen " + "and ink Color is " + inkColor);
	}
}

class Person {
	private String fName;
	private String lastName;
	private char gender;
	private int age;
	private String address;
	String data;

	public void setFirstName(String firstName) {
		this.fName = firstName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public void setGender(char gender) {
		this.gender = gender;
	}

	public void setAge(int age) {
		if(age<1){
			throw new IllegalArgumentException("Invalid age");
		}
		this.age = age;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getFirstName() {
		return fName;
	}

	public String getLastName() {
		return lastName;
	}

	public char getGender() {
		return gender;
	}

	public int getAge() {
		return age;
	}

	public String getAddress() {
		return address;
	}
}
