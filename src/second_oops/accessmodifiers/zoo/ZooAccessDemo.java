package second_oops.accessmodifiers.zoo;

import second_oops.accessmodifiers.animal.Animal;
import second_oops.accessmodifiers.pet.Dog;

/**
 * ZooAccessDemo — NON-subclass in a DIFFERENT package (`zoo` vs `animal`).
 *
 * Viewpoint 3: the outside world. ZooKeeper neither extends Animal nor shares
 * its package, so ONLY public members of Animal are reachable from here.
 * It also drives the other two viewpoints so the whole boundary map is
 * printed in one run.
 */
public class ZooAccessDemo {

    public static void main(String[] args) {

        System.out.println("=== A. Zoo view: DIFFERENT package, NOT a subclass ===");
        Animal animal = new Animal();

        // public: works from anywhere — the only level visible to total strangers.
        System.out.println("public field    : " + animal.publicName);
        animal.publicMethod();

        // protected: NOT visible here. A subclass in another package would see
        // these members, but ZooAccessDemo is not a subclass:
        //
        //   System.out.println(animal.protectedName);
        //   Error: protectedName has protected access in Animal
        //
        //   animal.protectedMethod();
        //   Error: protectedMethod() has protected access in Animal
        System.out.println("protected field : blocked (not a subclass)");

        // default: package-private never leaves the defining package:
        //
        //   System.out.println(animal.defaultName);
        //   Error: defaultName is not public in Animal; cannot be accessed from outside package
        //
        //   animal.defaultMethod();
        //   Error: defaultMethod() is not public in Animal; cannot be accessed from outside package
        System.out.println("default field    : blocked (different package)");

        // private: blocked everywhere outside Animal itself:
        //
        //   System.out.println(animal.privateName);
        //   Error: privateName has private access in Animal
        System.out.println("private field    : blocked (private to Animal), getter gives: "
                + animal.getPrivateName());

        System.out.println("\n=== B. Animal's own class: every level accessible ===");
        animal.everythingInsideMyOwnClass();

        System.out.println("\n=== C. Same-package class (AnimalClinic) ===");
        new second_oops.accessmodifiers.animal.AnimalClinic().treatAnimal();

        System.out.println("\n=== D. Cross-package subclass (Dog) ===");
        Dog dog = new Dog();
        dog.crossPackageSubclassView();
        dog.protectedOnlyThroughInheritance();

        System.out.println("\n=== SUMMARY ===");
        System.out.println("private   -> only inside Animal.");
        System.out.println("default  -> inside package second_oops.accessmodifiers.animal.");
        System.out.println("protected -> package + subclasses anywhere (via inheritance).");
        System.out.println("public    -> everywhere, as the Zoo demonstrated.");
    }
}
