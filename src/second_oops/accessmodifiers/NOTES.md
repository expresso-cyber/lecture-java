# Access Modifiers — Notes

Java has 4 access modifiers that control WHO can see a field, method, or constructor.
(There are also non-access modifiers: static, final, abstract, synchronized.)

## The visibility table

| Modifier   | Same class | Same package | Subclass in ANOTHER package | Everywhere (world) |
|------------|:----------:|:------------:|:---------------------------:|:-------------------:|
| private    | YES        | no           | no                          | no                  |
| default    | YES        | YES          | no                          | no                  |
| protected  | YES        | YES          | YES                         | no                  |
| public     | YES        | YES          | YES                         | YES                 |

"default" is not a keyword — it is what you get when you write NOTHING:
    String name;          // package-private (default)

## Why this demo uses SUB-PACKAGES
private and default are invisible outside the defining package, and protected has
special behaviour for subclasses. To actually SEE those boundaries we need classes
standing in different packages:

    second_oops/accessmodifiers/animal/   Animal, AnimalClinic   (defining package)
    second_oops/accessmodifiers/pet/       Dog extends Animal     (subclass, other pkg)
    second_oops/accessmodifiers/zoo/       ZooAccessDemo          (stranger, other pkg)

Same three viewpoints:
1. AnimalClinic (SAME package, not a subclass):
   may use public, protected, default members; NOT private ones.
2. Dog (DIFFERENT package, but a SUBCLASS):
   may use public and protected members; NOT default, NOT private.
   Note: Dog can touch protected members only through inheritance
   (on `this` / objects of Dog type), not on a bare `new Animal(...)` reference.
3. ZooAccessDemo (DIFFERENT package, NOT a subclass):
   may use public members ONLY. Every other level is a compile error,
   shown as commented lines in the code with the exact error explained.

## Choosing a modifier (practical guide)
- Fields: private by default (encapsulation).
- Constructors/methods for general use: public.
- Members meant for subclasses only: protected.
- Members used by helper classes inside the same package: default (package-private).
- Utility entry points: public static (e.g. main).

## Rules worth remembering
- Top-level classes can only be public or default (never private/protected).
- private + final on fields = truly immutable via constructor assignment.
- protected includes package access PLUS subclass access from other packages.
- Access modifiers apply to fields, methods, constructors, and nested classes.
- Violations are COMPILE-TIME errors, not runtime errors.

## Files and roles
- animal/Animal.java        the class under test with one member per level.
- animal/AnimalClinic.java  same-package, non-subclass viewpoint.
- pet/Dog.java              cross-package subclass viewpoint.
- zoo/ZooAccessDemo.java    cross-package stranger viewpoint + main() that prints
                            what each viewpoint is allowed to do.
