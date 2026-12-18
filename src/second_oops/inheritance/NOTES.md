# Inheritance — Notes (detailed)

## 1. Definition
Inheritance lets a child class (subclass) acquire the fields and methods of a
parent class (superclass) with the keyword `extends`. It represents an IS-A bond.

Real example used here:
    Vehicle -> Car -> ElectricCar        (multilevel)
    Vehicle -> Motorbike                  (makes the hierarchy "hierarchical" too)

Car IS-A Vehicle. ElectricCar IS-A Car. If a sentence like that sounds wrong,
inheritance is the wrong tool — use composition instead.

## 2. Why use it
- Code reuse: brand/year/start() are written once in Vehicle.
- Extensibility: Car adds doors + refuel(); ElectricCar adds battery.
- Polymorphism: a Vehicle variable may refer to a Car or Motorbike object.
- Maintenance: fix a bug in Vehicle once; every subclass benefits.

## 3. Types of inheritance
- Single:        Parent -> Child
- Multilevel:    A -> B -> C (Vehicle -> Car -> ElectricCar)
- Hierarchical:  one parent, many children (Vehicle -> Car, Vehicle -> Motorbike)
- Multiple (one class extends two classes): FORBIDDEN in Java.
  Reason: the Diamond Problem. If both parents define start(), which one does
  the child inherit? Ambiguous, so Java disallows it. Interfaces (see
  abstraction package) allow "multiple inheritance of type" because a class
  can implement many interfaces and default methods are resolved by rules.

## 4. Constructor chaining (very important)
- A child constructor's FIRST statement always invokes a parent constructor:
      super(arguments);
- If you write no super(...) call, Java silently inserts `super()` — which fails
  to compile when the parent has only parameterised constructors.
- Constructors are NEVER inherited, only chained.
- Order of execution when you do `new ElectricCar(...)`:
      Vehicle constructor -> Car constructor -> ElectricCar constructor
  Watch the printed lines in InheritanceDemo to see exactly this order.

## 5. The `super` keyword — two jobs
- super(args)  : call the parent CONSTRUCTOR (must be first statement).
- super.method(): call the parent's version of an OVERRIDDEN method.
  Car.showInfo() and ElectricCar.showInfo() both call super.showInfo() first,
  so each level ADDS detail instead of replacing the parent's output.

## 6. What gets inherited
- public/protected/package fields and methods: yes.
- private members: they EXIST inside the child object (they were initialised by
  the parent constructor) but the child cannot write `super.privateField` —
  access must go through public/protected methods of the parent.
- static members: belong to the class; shared by the whole hierarchy
  (vehicleCount in Vehicle).
- Constructors and initialiser blocks: not inherited.

## 7. Overriding vs overloading (frequent exam question)
Overriding:
- same method name AND same parameter list, defined in the child class.
- must not reduce visibility (public stays public).
- cannot override final/static/private methods.
- resolved at RUNTIME using the ACTUAL object type.
- Always mark with @Override so the compiler catches typos.

Overloading:
- same name, DIFFERENT parameter list, within the same class.
- resolved at COMPILE time using the reference type.
- More examples live in second_oops/polymorphism.

## 8. Rules and limits
- final class: cannot be extended (e.g. String, Integer).
- final method: inherited but cannot be overridden (Vehicle.finalRule()).
- Every class implicitly extends java.lang.Object, so toString()/equals()/hashCode()
  are available everywhere and can themselves be overridden.
- Prefer a shallow hierarchy; deep chains become hard to maintain.

## Files in this package
- Vehicle.java       the parent (brand, year, start(), showInfo(), finalRule()).
- Car.java           child: adds doors/fuel, overrides showInfo(), adds refuel().
- ElectricCar.java   grandchild: adds battery, overrides start() and showInfo().
- Motorbike.java     second child of Vehicle (shows hierarchical inheritance).
- InheritanceDemo.java  main(): runs single/multilevel/hierarchical demos,
  constructor chaining, super usage, runtime polymorphism, static shared field.
