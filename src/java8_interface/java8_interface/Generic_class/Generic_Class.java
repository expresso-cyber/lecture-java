
package Generic_class;

public class Generic_Class {
    public static void main(String[] args) {
        // Generic class: In generic class we can decide what data should be provided to the variables and methods when we create a object of the class.
        A<String,Integer,Boolean> a = new A<>();
        a.data = "Hello";
        System.out.println(a.add(20));
    }
    
}

class A<S,I,B>{
    S data;

    I add(I a){
        return a;
    }
}