package upcasting;

public class Upcasting {
    public static void main(String[] args) {
        A b = new B();
        b.show();
    }
}

class A{
    void show(){
        System.out.println("This is show method of A");
    }
    
}
/**
 * B
*/
class B extends A{
    void show(){
        System.out.println("This is Display method of A");
    }
    void display(){
        System.out.println("This is Display method of B");
    }
    
    
}
