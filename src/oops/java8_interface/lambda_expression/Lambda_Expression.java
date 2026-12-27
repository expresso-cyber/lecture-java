package lambda_expression;

import java.util.function.*;

public class Lambda_Expression {
    public static void main(String[] args) {
        // lambda expression:
        // The method which has no name.
        // We can create lambda expression for only functional interface ( the interface which has exactly one abstract method).
        // Whatever we write into this lambda expression will written directly into the body of interface abstract method. then we can call it using the interface variable and abstract method name ( i.e, interfaceName.abstractMethodName)

        I i = (a,b) -> a+b;
        System.out.println(i.add(20, 30));
        
        J j = a -> a%2==0;
        System.out.println(j.isEven(23));

        Predicate<Integer> p = a -> a%2==0;
        System.out.println(p.test(30));
    }
}

/**
 * I
 */
interface I {
    int add(int a,int b);
}

/**
 * J
 */
interface J {
    boolean isEven(int a);    
}