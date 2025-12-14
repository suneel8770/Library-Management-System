# Library Management System

## Overview
This project is a simple Library Management System implemented in Java.
It helps librarians manage books, patrons, and the lending process.
The project is designed to demonstrate Object-Oriented Programming (OOP),
SOLID principles, and the use of common design patterns.

No database or external APIs are used. Data is stored in memory using
Java collections.

---

## Features

### Book Management
- Add, update, and remove books
- Search books by title, author, or ISBN
- Track availability of books

### Patron Management
- Add and update library members (patrons)
- Track patron borrowing history

### Lending Process
- Checkout books to patrons
- Return books and update availability

---

## Technologies Used
- Java (JDK 21)
- OOP Concepts (Encapsulation, Abstraction, Polymorphism)
- Java Collections (List, Map)
- IntelliJ IDEA

---

## Project Structure

src
└── com
└── library
├── model
├── repository
├── service
├── factory
├── strategy
├── exception
├── util
└── Main.java


---

## Design Patterns Used

- **Factory Pattern**  
  Used to create `Book` objects in a centralized and clean way.

- **Strategy Pattern**  
  Used to implement different search strategies (by title, author, ISBN).

---

## Class Diagram

Book --------> BookRepository --------> BookService
| |
| LendingService
| |
Patron ------> PatronRepository ------> PatronService



---

## How to Run

1. Clone the repository
2. Open the project in IntelliJ IDEA
3. Make sure JDK 21 is configured
4. Run the `Main.java` file

---