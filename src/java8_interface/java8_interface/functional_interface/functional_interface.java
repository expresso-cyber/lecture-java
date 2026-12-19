package functional_interface;

public class functional_interface {
    /*
    Functional Interface: Interface which has exactly one abstract method , and default and static method can be more than one.
    * Categories of functional interface
    1 => consumer functional interface (example : void display(int a))
    2 => supplier functional interface (example : void display())
    3 => predicate functional interface (example : boolean display(int a))
    4 => function functional interface (example : int display(int a))
    */
}


/**
 * I
 */
interface P {
    void display();
    
    default void show(){
        System.out.println("This is the default method of Interface P");
    }
}