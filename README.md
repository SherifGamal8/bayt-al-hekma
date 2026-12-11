# Bayt Al Hekma Library

Console program for a small library. Staff can add items (book, magazine, DVD), register members (student, teacher), borrow and return items, and see the late fee when something is returned late.

## How to run

You need Java 17 or newer.

```
javac *.java
java Main
```

## Classes

- LibraryItem - abstract parent for Book, Magazine and DVD
- Member - parent for Student and Teacher
- Library - keeps the two arrays (max 10 each) and has the borrow / return rules
- Main - the menu

## Late fees

- Book: EGP 0.50 per day
- Magazine: EGP 0.25 per day
- DVD: EGP 1.00 per day

## Limits

- Student can hold 3 items
- Teacher can hold 5 items

Everything is stored in memory only, so the data is gone when the program closes.
