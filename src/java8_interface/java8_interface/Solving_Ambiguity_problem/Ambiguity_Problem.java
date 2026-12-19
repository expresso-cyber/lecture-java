package Solving_Ambiguity_problem;

public class Ambiguity_Problem{
    public static void main(String[] args) {
        childClass cc = new childClass();
        cc.show();
    }
}

/**
 * I
 */
interface I {
    default void show(){
        System.out.println("This is method of I");
    }
}

interface  J{
    default void show(){
        System.out.println("This is method of I");
    }
}

class childClass implements I , J{
    public void show(){
        // I.super.show(); // to get the method of interface I
        J.super.show(); // to get the method of interface J
    }
}

