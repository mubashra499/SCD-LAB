# Library Management System - User Manual (for librarians)

This short manual explains **how to use** the finished program from the outside. (Developers: see the generated
API documentation instead.)

## Starting the program

Build once, then run:

```
mvn clean package
java -cp target/classes com.hitms.lms.Lab11Main
```

The demo program prints its results in the terminal.

## What the system can do

| Task | What happens | Possible message |
|---|---|---|
| Add an item (book, DVD, magazine) | The item joins the catalogue with its number of copies | "Item already in catalogue" if the title exists |
| Register a member | The member is stored under the id you give (for example M001) | "Member already registered" if the id exists |
| Issue an item | One copy leaves the shelf; the number of copies left is shown | "No copies of '...' are available" or "'...' is not in the catalogue" |
| Return an item | One copy goes back on the shelf | "'...' is not in the catalogue" |
| Check a loan | The due date is the issue date plus the loan period | overdue notices (see below) |

## Loan periods

| Item type | Days |
|---|---|
| Book | 21 |
| DVD | 7 |
| Magazine | 3 |

## Late fines

* The first **5** days after the due date are free.
* After that, **0.5** is charged for each extra day.
* The fine never exceeds **20**.

Example: 10 days overdue = (10 - 5) x 0.5 = 2.5; 45 days overdue = 20 (maximum).

## Overdue notices

When a loan is past its due date, everybody who registered for notices (e-mail, librarian dashboard) is told how many days it is
overdue.
