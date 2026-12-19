package default_and_static_methods;

import java.lang.reflect.Method;

public class Normal_Method {
    // In java 8+ the main change in interface is that we can write normal method using default and static keyword.
   // So it means:
   // we can create a sub-class which inherits the interface using implements keyword 
   // default and static method difference in interfacedefault Method in interface => We can access the default method of the interface by creating an object of the class static Method in interface => As static belongs to the interface/class , not to the particular object , because it's memory is allocated in memory one time. So we can access the static method using interfaceName.methodName
   // 
   // Note:
   // 
   // 1 => // In interface we cannot inherit the interface static method in the sub-class  as static belongs to the interface/class, not to the object of the sub-class.Also the static method of interface cannot be inherited and called from sub-class either it be through object or through subClassName.staticMethodName, in both the case in interface it will not work.
   // 
   // But in the case of class, what we can do is we can access the static method of class using subClassName.staticMethodName

}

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
