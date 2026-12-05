# Lab 07 - Post-Lab Conceptual Review & Critical Analysis

**Q1. What is the difference between an abstract class and an interface in Java, and when would you choose each for `LibraryItem`?**

An abstract class can hold state (fields), constructors and ready-made method bodies as well as abstract methods, and a
class can extend only **one** class. An interface describes a capability or contract (traditionally without state);
a class can implement **many** interfaces. For `LibraryItem` I chose an **abstract class** because all items share
data and behaviour (title, id, copy counts, `issueCopy`, `returnCopy`) and the "is-a" relationship is strong: a Book *is* a
library item. I would add an **interface** for a separate capability that cuts across types, for example
`Renewable` or `Reservable`, which both books and DVDs could implement without sharing code.

**Q2. Explain method overriding and how it enables polymorphism at runtime in Java.**

Overriding means a subclass provides its own implementation of a method that it inherits (same name and parameters,
marked `@Override`), for example `DVD.getLoanPeriodDays()` returns 7 while `Book.getLoanPeriodDays()` returns 21. When a
method is called through a variable of the supertype type (`LibraryItem item`), the JVM decides at runtime, from the real
object, which version to run. This is dynamic dispatch, so one piece of code (`item.getLoanPeriodDays()`) behaves
correctly for every subtype, including subtypes added later.

**Q3. Why does storing mixed subtypes in one `List<LibraryItem>` work correctly, even though each item behaves differently?**

A `Book`, `DVD` and `Magazine` are all `LibraryItem`s (substitutability), so the list's element type accepts each of
them. The list only promises that each element has the `LibraryItem` methods. When one of them is called, dynamic
dispatch runs the overriding method of the actual object, so each item behaves according to its real type
(21, 7 and 3 days) while the code that loops over the list stays identical.
