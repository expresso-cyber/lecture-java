# second_oops — OOP Concepts with Notes

This folder explains every core OOP concept with small, runnable Java demos.
Each concept lives in its own package with its own NOTES.md.

```
second_oops/
├── README.md                  <- you are here (master notes)
├── encapsulation/             <- pillar 1: encapsulation (data hiding)
├── inheritance/               <- pillar 2: inheritance (explained in detail)
├── polymorphism/              <- pillar 3: polymorphism (overloading + overriding)
├── abstraction/               <- pillar 4: abstraction (abstract class + interface, in detail)
└── accessmodifiers/           <- all 4 access modifiers, demoed across SUB-PACKAGES
    ├── NOTES.md               <- modifier table + rules
    ├── animal/                <- defines Animal (the class being accessed)
    ├── pet/                   <- Dog EXTENDS Animal (different package, subclass)
    └── zoo/                   <- ZooKeeper uses Animal (different package, non-subclass)
```

## How to run everything (from the `java_questions` folder)

```
javac second_oops\encapsulation\*.java ; java -cp . second_oops.encapsulation.EncapsulationDemo
javac second_oops\inheritance\*.java ; java -cp . second_oops.inheritance.InheritanceDemo
javac second_oops\polymorphism\*.java ; java -cp . second_oops.polymorphism.OverloadDemo ; java -cp . second_oops.polymorphism.OverrideDemo
javac second_oops\abstraction\*.java ; java -cp . second_oops.abstraction.AbstractionDemo
javac second_oops\accessmodifiers\animal\*.java second_oops\accessmodifiers\pet\*.java second_oops\accessmodifiers\zoo\*.java ; java -cp . second_oops.accessmodifiers.zoo.ZooAccessDemo
```

---

## The 4 pillars of OOP (simple definitions)

1. **Encapsulation** — bundle data (fields) and the methods that act on it into one class,
   and hide the data behind methods (getters/setters) so nobody can corrupt it.
   "Protect the data, expose the behaviour."
   -> See `encapsulation/` (BankAccount hides `balance` behind validated methods).

2. **Inheritance** — a child class acquires the fields and methods of a parent class,
   modelling an IS-A relationship. Write common code once, extend it everywhere.
   -> See `inheritance/` (Vehicle -> Car -> ElectricCar, explained in detail below).

3. **Polymorphism** — "one name, many forms".
   - Compile-time: method OVERLOADING (same name, different parameters).
   - Runtime: method OVERRIDING (child redefines parent method; JVM picks the object's version).
   -> See `polymorphism/`.

4. **Abstraction** — show only WHAT an object does, hide HOW it does it.
   Achieved with abstract classes and interfaces.
   -> See `abstraction/` (Shape, Payment, explained in detail below).

---

## INHERITANCE in detail

**Definition.** Inheritance lets class B (child/subclass) acquire the members of class A
(parent/superclass) using `extends`. The child can then add new members or override
existing ones. Model only real IS-A relationships: a `Car` IS-A `Vehicle`.

**Why it exists**
- Reusability: common logic (brand, year, start()) is written once in `Vehicle`.
- Extensibility: `Car` adds doors/refuel; `ElectricCar` adds battery — no copy-paste.
- Polymorphism: a `Vehicle` reference can point to any subclass object.
- Clean hierarchy that mirrors the real world.

**Types supported in Java (with classes)**
- Single: A -> B
- Multilevel: A -> B -> C (Vehicle -> Car -> ElectricCar)
- Hierarchical: A -> B, A -> C (Vehicle -> Car and Vehicle -> Motorbike)
- Multiple (class extending two classes): NOT allowed — the Diamond Problem:
  if both parents define `start()`, which one wins? Ambiguous, so Java bans it.
  Interfaces are the workaround: a class may implement many interfaces.

**Mechanics you must know**
- Constructor chaining: the child constructor's FIRST statement calls `super(...)`.
  If omitted, Java inserts an implicit `super()` — a compile error if the parent lacks
  a no-arg constructor. Constructors are never inherited.
- `super.method()` reuses the parent's version of an overridden method.
- `private` members of the parent exist inside the child object but are not directly
  accessible from child code; use protected/package fields or public getters.
- `final` class = cannot be extended; `final` method = cannot be overridden.
- Every class implicitly extends `java.lang.Object` (root of the hierarchy).

**Overriding vs overloading (classic confusion)**
- Overriding: same name AND same parameter list, in a child class. Resolved at RUNTIME.
- Overloading: same name, DIFFERENT parameter list, in the same class. Resolved at COMPILE time.

---

## ABSTRACTION in detail

**Definition.** Abstraction exposes essential behaviour and hides implementation detail.
You call `list.add(x)` without knowing whether it is an array or a linked list underneath.
It answers "WHAT", while encapsulation answers "HOW do I protect the data".

**Two tools in Java**

1. `abstract class`
   - Declared with `abstract class Shape { ... }`; cannot be instantiated.
   - May contain BOTH abstract methods (no body, ends with `;`) and concrete methods.
   - May have fields and constructors — subclasses call them via `super(...)`.
   - A subclass MUST implement every abstract method, or itself be declared abstract.
   - Use it when related classes share state + partial behaviour (name, describe()).

2. `interface`
   - A pure contract: `interface Payment { void pay(double amount); }`.
   - Methods are implicitly `public abstract`; fields are implicitly
     `public static final` (constants).
   - Since Java 8 an interface may also have `default` methods (with body, inherited
     by implementers) and `static` methods.
   - A class uses `implements` and may implement MANY interfaces — this is how Java
     sidesteps the diamond problem for multiple inheritance of type.
   - Use it when unrelated classes share only a capability (payable, printable).

**How abstraction and inheritance cooperate**
Abstraction declares the contract (`area()`), inheritance passes it down
(`Shape -> Circle`), and the subclass fulfils it (its own `area()` formula).
Together with a parent-typed reference this gives runtime polymorphism: loop over
`Shape[]` and each object computes area its own way.

---

## ACCESS MODIFIERS (quick view — full table in accessmodifiers/NOTES.md)

| Modifier    | Same class | Same package | Subclass (other pkg) | World |
|-------------|:-----------:|:------------:|:--------------------:|:-----:|
| private     | yes        | no           | no                   | no    |
| default     | yes        | yes          | no                   | no    |
| protected   | yes        | yes          | yes                  | no    |
| public      | yes        | yes          | yes                  | yes   |

The demo splits classes into sub-packages (`animal`, `pet`, `zoo`) because
package-private (default) and protected visibility can only be truly observed
by standing OUTSIDE the defining package.

---

## Where each concept is demoed

| Concept        | Package / class to run                                   |
|----------------|----------------------------------------------------------|
| Encapsulation  | second_oops.encapsulation.EncapsulationDemo               |
| Inheritance    | second_oops.inheritance.InheritanceDemo                  |
| Polymorphism   | second_oops.polymorphism.OverloadDemo, OverrideDemo     |
| Abstraction    | second_oops.abstraction.AbstractionDemo                  |
| Access mods    | second_oops.accessmodifiers.zoo.ZooAccessDemo           |
