package Anonymous_class;

public class Anonymous_Class {
    public static void main(String[] args) {

        /*
        Anonymous class: A class which has body but does nto has class keyword and name. This is used when we want to create the store the data and method of the interface/class, here the object class/interface is not created  , instead the anaonymous class implements/extends the interface/class and store in the respective interface/class variable 
         */

        I i = new I() {
            public void show(){
                System.out.println("This is show method body of interface abstract method, interface is being implemented using the anonymous class");
            };
        };

        i.show();
    }
}

/**
 * I
 */
interface I {
    void show();
}
