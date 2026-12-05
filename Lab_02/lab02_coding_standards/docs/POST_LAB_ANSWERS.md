# Lab 02 - Post-Lab Conceptual Review & Critical Analysis

**Q1. What is the difference between a Javadoc comment and an inline comment, and when should each be used?**

A Javadoc comment (`/** ... */`) documents a class, method or field for *users* of that code. It has a
summary sentence plus tags such as `@param` and `@return`, and the `javadoc` tool and IDE tooltips turn it into
documentation. Use it on every public class and method. An inline comment (`// ...`) sits inside a method and
explains something non-obvious to the person reading the code, usually *why* it is done that way (for example, why a
percentage is turned into a fraction first). Use it sparingly, never to repeat what the code already says.

**Q2. Give two examples of misleading variable or method names and explain why they are problematic.**

1. A method called `getBook()` that also deletes the book from the shelf: the name promises a harmless read,
   so callers do not expect the side effect and introduce bugs.
2. A variable `days` that actually stores a number of *milliseconds*, or a list called `bookCount`:
   readers trust the name, use the value in the wrong units or type, and produce wrong results.
   (Single letters like `d` and `x` are also problematic because they carry no meaning.)

**Q3. Why does the Java style guide recommend consistent brace placement and blank-line spacing between members?**

Consistent layout makes code predictable: readers recognise the structure quickly, so they spend their attention on
logic rather than formatting. Blank lines separate members visually, and a fixed brace style prevents arguments,
noisy version-control diffs and mistakes such as a statement that looks like it belongs inside a block but does not.
Tools like Checkstyle can then enforce the same style for every team member automatically.
