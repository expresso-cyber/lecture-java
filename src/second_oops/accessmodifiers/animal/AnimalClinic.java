package second_oops.accessmodifiers.animal;

/**
 * AnimalClinic — SAME package as Animal (`animal`), NOT a subclass of it.
 *
 * Viewpoint 1: the same-package stranger. Because it sits inside the same
 * package, Java grants it access to Animal's public, protected, AND default
 * members. Only private stays unreachable.
 */
public class AnimalClinic {

    public void treatAnimal() {
        // Fresh object, same package as Animal.
        Animal patient = new Animal();

        System.out.println("--- AnimalClinic (same package, NOT a subclass) ---");

        // public: always fine.
        System.out.println("public field    : " + patient.publicName);
        patient.publicMethod();

        // protected: fine here because AnimalClinic is in the SAME package
        // as Animal. (protected = package access + subclass access.)
        System.out.println("protected field : " + patient.protectedName);
        patient.protectedMethod();

        // default (package-private): fine here, again purely because of the
        // same package. This is exactly what "package-private" means.
        System.out.println("default field    : " + patient.defaultName);
        patient.defaultMethod();

        // private: NOT accessible. The line below is left commented because
        // it does not compile:
        //
        //   System.out.println(patient.privateName);
        //   Error: privateName has private access in Animal
        //
        //   patient.privateMethod();
        //   Error: privateMethod() has private access in Animal
        System.out.println("private field    : only via getter -> " + patient.getPrivateName());
        patient.usePrivateMethod();   // public wrapper that calls the private method
    }
}
