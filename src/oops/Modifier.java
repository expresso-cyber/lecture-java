package oops;

public class Modifier {
	static void main(String[] args) {
		// * Explanation 1 =>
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



        // * Explanation 2
		/**
		 * {
		//  * // PACKAGE
        // A package groups related classes, interfaces, and other types.
        // Example: package oops;

        // MODIFIERS
        // Modifiers control the accessibility or behavior of classes,
        // methods, variables, and other program elements.

        // 1) ACCESS MODIFIERS

        // public:
        // Accessible wherever the declaring class is accessible
        // and other access rules permit it.

        // private:
        // Accessible within the declaring class only.

        // protected:
        // Accessible within the same package and, under Java's
        // protected-access rules, in subclasses from other packages.

        // default (package-private):
        // When no access modifier is specified, access is allowed
        // within the same package.
        // Note: "default" is not a keyword for this access level.

        // 2) NON-ACCESS MODIFIERS

        // static:
        // A static variable belongs to the class and is shared
        // by all objects of that class.
        // A static method can directly access static members.
        // To access instance members, it needs an object.
        // The keywords this and super cannot be used in static context.

        // abstract:
        // An abstract class cannot be instantiated directly.
        // An abstract method has no body and must be implemented
        // by a concrete subclass, unless that subclass is also abstract.

        // final:
        // A final variable can be assigned only once.
        // A final method cannot be overridden.
        // A final class cannot be extended.
        // A final object reference cannot be reassigned, but the
        // referenced object's state may still be changed.

        // StackOverflowError
        // Can occur when a thread's call stack becomes exhausted.
        // A common cause is recursion without a proper base case.

        // Accessing a public static variable using the class name.// PACKAGE
        // A package groups related classes, interfaces, and other types.
        // Example: package oops;

        // MODIFIERS
        // Modifiers control the accessibility or behaviour of classes,
        // methods, variables, and other program elements.

        // 1) ACCESS MODIFIERS

        // public:
        // Accessible wherever the declaring class is accessible
        // and other access rules permit it.

        // private:
        // Accessible within the declaring class only.

        // protected:
        // Accessible within the same package and, under Java's
        // protected-access rules, in subclasses from other packages.

        // default (package-private):
        // When no access modifier is specified, access is allowed
        // within the same package.
        // Note: "default" is not a keyword for this access level.

        // 2) NON-ACCESS MODIFIERS

        // static:
        // A static variable belongs to the class and is shared
        // by all objects of that class.
        // A static method can directly access static members.
        // To access instance members, it needs an object.
        // The keywords this and super cannot be used in static context.

        // abstract:
        // An abstract class cannot be instantiated directly.
        // An abstract method has no body and must be implemented
        // by a concrete subclass, unless that subclass is also abstract.

        // final:
        // A final variable can be assigned only once.
        // A final method cannot be overridden.
        // A final class cannot be extended.
        // A final object reference cannot be reassigned, but the
        // referenced object's state may still be changed.

        // STACKOVERFLOWERROR
        // Can occur when a thread's call stack becomes exhausted.
        // A common cause is recursion without a proper base case.
		 * }
		 */


		// ********* Explanation 3 ************
		/**
		 * {
		 * // PACKAGE
        // A package is a group of related classes and interfaces.

        // MODIFIER
        // A modifier defines the accessibility or behaviour
        // of a class, variable, method, or constructor.

        // TYPES OF MODIFIERS

        // 1) ACCESS MODIFIERS

        // public:
        // A public class or member can be accessed from other
        // packages if the class and other access rules allow it.

        // private:
        // A private member can be accessed only within the
        // class in which it is declared.

        // protected:
        // A protected member can be accessed within the same
        // package and by subclasses in other packages,
        // subject to Java's protected access rules.

        // default (package-private):
        // If we do not specify an access modifier, it has
        // default access.
        // It can be accessed only within the same package.

        // 2) NON-ACCESS MODIFIERS

        // static:
        // A static variable or method belongs to the class,
        // not to individual objects.
        // We can access static members using the class name.
        // A static method cannot directly access non-static
        // members without creating an object.
        // We cannot use this or super directly in a static method.

        // abstract:
        // An abstract class cannot be instantiated directly.
        // An abstract method has no method body.
        // A concrete subclass must implement inherited abstract
        // methods unless it is also abstract.

        // final:
        // A final variable can be assigned only once.
        // A final method cannot be overridden.
        // A final class cannot be extended.

        // StackOverflowError
        // It can occur when the call stack runs out of space.
        // One common cause is recursion without a proper base case.

        // Accessing a public static variable using the class name.
        PublicDemo.a = 20;
        System.out.println(PublicDemo.a);

        // We cannot access a private variable directly
        // from another class.
        // We use a getter to read its value and a setter
        // to update its value.

        PrivateDemo.setB(30);
        System.out.println(PrivateDemo.getB());
		 * }
		 */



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

