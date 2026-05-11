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