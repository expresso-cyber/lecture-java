# Polymorphism — Notes

## Definition (simple words)
Polymorphism = "one name, many forms". The same method name behaves differently
depending on the arguments (compile time) or the actual object (runtime).

## Two kinds in Java

### A) Compile-time polymorphism = METHOD OVERLOADING
- Several methods share a name but differ in the parameter list
  (count, type, or order). Return type alone is NOT enough to overload.
- The compiler picks the matching version while compiling — hence "compile-time".
- Also applies to constructors (constructor overloading).
- Shown in OverloadDemo.java: printDetails() with 0/1/2/3 parameters.

### B) Runtime polymorphism = METHOD OVERRIDING
- A child class redefines an inherited method with the SAME signature.
- A parent-type reference may hold a child object (upcasting):
      Notification n = new EmailNotification(...);
- Calling n.send() runs the CHILD's version, because the JVM looks at the
  ACTUAL object on the heap, not the type of the variable. This lookup is
  called dynamic method dispatch.
- Shown in OverrideDemo.java: a Notification[] loop sends each item via its own
  channel (email, SMS) with one line of code.

## Rules worth memorising
- Overload = same name, different parameters, same class scope, compile-time.
- Override = same name, same parameters, in a subclass, runtime; use @Override.
- You cannot override final, static, or private methods.
- An overridden method cannot throw broader checked exceptions or reduce visibility.
- Casting: parent -> child reference needs an explicit cast; child -> parent is automatic.

## Files in this package
- OverloadDemo.java : compile-time polymorphism (overloaded methods + constructors).
- OverrideDemo.java : runtime polymorphism (Notification -> Email/SMS subclasses).
