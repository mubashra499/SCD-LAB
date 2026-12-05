# Lab 08 - Post-Lab Conceptual Review & Critical Analysis

**Q1. What problem does the Singleton pattern solve, and what risk does it introduce if used incorrectly (e.g. in multi-threaded code)?**

Singleton guarantees that a class has exactly one instance and gives everyone one access point to it. In the LMS
this makes sure every part of the program uses the same `LibraryDatabase`, rather than separate copies holding
different data. The risk in multi-threaded code is the lazy creation: two threads can both see `instance == null` at
the same time and each create an object, so there are two "singletons" with separate data. It is prevented by
synchronising `getInstance()` (as done here), using an eager `static final` instance or the holder-class idiom. A second
risk is that Singletons are global state: they hide dependencies and make unit tests depend on each other
(which is why `LibraryDatabase` has a `clear()` method).

**Q2. How does the Factory pattern decouple object creation from the code that uses the objects?**

The calling code asks the factory for an item by a type name and receives a `LibraryItem`. It never writes
`new Book(...)` or `new DVD(...)` and does not import the concrete classes. The decision of which class to
instantiate (and how to build it) is in one place. A new item type, or a change in constructors, then needs a change only
in the factory and the new class, not in every place that creates items, and the user code keeps working through the
common `LibraryItem` type.

**Q3. Describe a real-world scenario, other than overdue notifications, where the Observer pattern would be useful.**

A stock or news app: when the price of a share changes (the subject), every screen widget, price-alert service and
portfolio calculator that registered as an observer is updated automatically. Other examples are a "notify me when
back in stock" button in an online shop, a GUI where changing a model updates several views, or a YouTube channel
notifying all subscribers of a new video. The subject does not need to know how many observers exist or what they do.
