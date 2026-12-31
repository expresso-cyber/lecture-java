# Encapsulation — Notes

## What it means (simple words)
Wrap the data (fields) and the code that guards it (methods) into ONE class,
and make the fields `private` so nobody outside can set them directly.
 outsiders must go through your methods, and your methods can VALIDATE.

Analogy: an ATM. You cannot touch the cash drawer (private balance);
you must use the screen/buttons (deposit(), withdraw()) and those
buttons check your limits.

## The recipe
1. Make every field `private`.
2. Provide `public` getters (read access) where reading is allowed.
3. Provide `public` setters (write access) only where writing makes sense,
   and add validation inside them.
4. Benefit: the internal representation can change later without breaking users.

## Rules to remember
- `private` = visible ONLY inside the class that declares it.
- Getter naming: `getX()` / `isX()` for boolean. Setter naming: `setX(value)`.
- Read-only field: give a getter, no setter.
- Validation lives in setters — never trust direct writes.
- Encapsulation is often paired with `this` to distinguish the field
  from the parameter of the same name.

## Files in this package
- BankAccount.java — the encapsulated class (private balance, validated methods).
- EncapsulationDemo.java — main(): proves outsiders cannot corrupt the account,
  and that an invalid withdrawal is rejected.

## One-line summary
Encapsulation = "data hiding + controlled access": private fields,
public behaviour.
