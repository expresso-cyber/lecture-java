package second_oops.accessmodifiers.pet;

import second_oops.accessmodifiers.animal.Animal;

/**
 * Dog — a SUBCLASS of Animal living in a DIFFERENT package (`pet` vs `animal`).
 *
 * Viewpoint 2: the cross-package subclass. This is the viewpoint that makes
 * `protected` interesting:
 *
 *   public    -> allowed (as everywhere).
 *   protected -> allowed ONLY through inheritance: Dog may use these members
 *                on itself (this) or on other Dog objects — but NOT on a
 *                plain `new Animal(...)` reference.
 *   default   -> NOT allowed: package-private does not cross packages,
 *                not even for subclasses.
 *   private   -> NOT allowed, same as everywhere outside Animal.
 */
public class Dog extends Animal {

    public void crossPackageSubclassView() {
        System.out.println("--- Dog (DIFFERENT package, IS a subclass of Animal) ---");

        // public: accessible from anywhere in the world.
        System.out.println("public field    : " + publicName);
        publicMethod();

        // protected: inherited, so Dog uses these as ITS OWN members.
        // No object reference is needed here — that is inheritance at work.
        System.out.println("protected field : " + protectedName);
        protectedMethod();

        // default (package-private): Animal and Dog live in DIFFERENT packages,
        // so these lines would NOT compile and are kept commented:
        //
        //   System.out.println(defaultName);
        //   Error: defaultName is not public in Animal; cannot be accessed from outside package
        //
        //   defaultMethod();
        //   Error: defaultMethod() is not public in Animal; cannot be accessed from outside package
        System.out.println("default field    : blocked (crosses packages)");

        // private: blocked for Dog exactly as it is for every stranger class.
        // System.out.println(privateName);   // COMPILE ERROR: private access in Animal
        System.out.println("private field    : blocked (private stays inside Animal)");
        System.out.println("private via getter: " + getPrivateName());
    }

    public void protectedOnlyThroughInheritance() {
        // Allowed: protectedMethod() applied to a Dog instance (this).
        protectedMethod();

        // Also allowed: protected access on ANOTHER Dog object.
        Dog other = new Dog();
        other.protectedMethod();

        // NOT allowed: protected access on an unrelated Animal reference.
        // The commented lines below do not compile even inside a subclass:
        //
        //   Animal animal = new Animal();
        //   animal.protectedMethod();
        //   Error: protectedMethod() has protected access in Animal
        //
        // Reason: outside the defining package, protected members may be touched
        // only through objects of the SUBCLASS type (JLS 6.6.2 rule).
        System.out.println("[Dog] protected used via this and via Dog references only.");
    }
}
