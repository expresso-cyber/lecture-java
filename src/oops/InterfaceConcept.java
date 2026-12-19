package oops;

interface X {
	void getData();
//    void showData();
}

interface Y {
	void getData();
}

class Z implements X,Y{
	public void getData(){

	}
}

public class InterfaceConcept {
	public static void main(String[] args) {
		// Interface:
		// Interface provide 100% abstraction, whereas abstract class provide up to 100% abstraction
		// We create interface using the interface keyword, to create abstract class we use abstract keyword
		// By default the data members ( variables ) of the interface is set to public static final, but in abstract class we have to explicitly provide abstract keyword to its method
		// By default the member functions ( methods ) of the interface has public abstract ( non-access modifier )
		// We can inherit inheritance using implements keyword , whereas in class we use extends keyword to inherit from the parent class
		// Using interface we can resolve the conflict of Diamond Ambiguity Problem
		// The method of the class which inherits the interface should be explicitly set to public

	}
}