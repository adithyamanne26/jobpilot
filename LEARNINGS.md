## Week 1 — Classes, Objects & Encapsulation

- A class is a blueprint, an object is a real instance built from it
- Fields should be private — nobody touches them directly
- Getters provide read access, setters provide controlled write access
- `this` keyword refers to the current object's field
- Setters should validate input before setting — defensive programming
- Never print passwords, even in development
- Always check for both null AND empty when validating collections
- Use toLowerCase() before string comparisons to handle case sensitivity

## Week 2 — Inheritance & Polymorphism

- `extends` lets a child class inherit fields and methods from a parent
- `@Override` means the child is replacing the parent's method
- `super.method()` calls the parent's version before adding child logic
- Polymorphism = same variable type, different behaviour at runtime
- A List<BaseJobFetcher> can hold any child type — swap without changing the loop
- Parent methods must be `public` for child classes in other packages to override them

## Week 3 — Interfaces & Abstraction

- Interface = a contract — defines what must be done, never how
- Abstract class = partial blueprint — some implemented, some forced on children
- `implements` = signing a contract, must provide all method bodies
- `extends` = inheriting identity and implementation from parent
- A class can implement multiple interfaces but extend only one class
- Multiple inheritance is blocked because two parents could have same method with different implementations — the Diamond Problem
- Interface methods are implicitly public — no need to write it
- Abstract methods have no body — just signature ending with semicolon
- You cannot instantiate an abstract class directly
- Use interface when unrelated classes share a capability
- Use abstract class when related classes share code but force child behaviour