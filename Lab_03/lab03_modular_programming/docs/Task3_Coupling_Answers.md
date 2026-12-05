# Lab 03 - Task 3: Cohesion & Coupling - Spot the Difference

Code: `demo/TightCouplingVersionA.java` and `demo/LooseCouplingVersionB.java`.

**Why Version A relies on tight coupling to a static field.**
`addItem` in Version A reads and changes the shared static `catalogueCount` field, so it cannot be used or tested
without that exact static state existing and being in a known condition. Every caller (and every test) shares and
changes the same hidden counter, so one use affects the next.

**Why Version B is easier to test and reuse.**
Version B takes the catalogue and the title as ordinary parameters and returns a new list, so each call is
independent and can be tested on its own. There is no hidden dependency on static state, and the same method can be
reused for any catalogue.
