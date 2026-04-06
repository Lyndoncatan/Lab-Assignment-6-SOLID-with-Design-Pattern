# NEU Library System — SOLID Refactoring with Design Pattern

## 📋 Problem Statement

The **NEU Library** offers a variety of resources, including:
- Books
- Theses
- Capstones
- Internet Access
- Journals
- Newspapers

Currently, the `Student` object has methods that directly depend on specific resource types:

```java
// ❌ BEFORE — Violates Dependency Inversion Principle (DIP)
public class Student {
    public void borrowBook(String title) { ... }
    public void borrowJournal(String title) { ... }
    public void borrowThesis(String title) { ... }
    public void borrowNewspaper(String title) { ... }
    // Adding a new resource type (e.g., AudioBook) requires
    // modifying this class — violating OCP and DIP!
}
```

### Problems with the Current Design

| Principle | Violation |
|-----------|-----------|
| **Dependency Inversion (DIP)** | `Student` (high-level module) depends directly on concrete resource types (low-level modules) instead of on abstractions. |
| **Open/Closed (OCP)** | Adding new resource types (e.g., AudioBook, E-Journal) requires modifying the `Student` class. |
| **Single Responsibility (SRP)** | `Student` must be aware of every specific resource type and its borrowing logic. |

---

## ✅ Proposed Solution

The solution applies the **Dependency Inversion Principle (DIP)** using the **Strategy Pattern**, where:

1. A `LibraryResource` **interface** serves as the abstraction that both the `Student` (high-level module) and all concrete resource types (low-level modules) depend upon.
2. An `AbstractLibraryResource` **abstract class** provides shared implementation to eliminate code duplication.
3. Each resource type (`Book`, `Thesis`, `Journal`, `AudioBook`, `EJournal`, etc.) is a **concrete class** that extends the abstraction.
4. The `Student` class has a **single generic method** `borrowResource(LibraryResource resource)` that works with **any** resource type.

### How SOLID Principles Are Upheld

| Principle | How It's Satisfied |
|-----------|-------------------|
| **S — Single Responsibility** | Each class has one clear responsibility: `Student` manages borrowing/returning; each resource class represents one resource type. |
| **O — Open/Closed** | New resource types (e.g., `AudioBook`, `EJournal`) are added by creating new classes — **no existing code is modified**. |
| **L — Liskov Substitution** | All resource subclasses can be used wherever `LibraryResource` is expected without breaking behavior. |
| **I — Interface Segregation** | `LibraryResource` defines only essential methods that all resources need. Resource-specific methods stay in their own classes. |
| **D — Dependency Inversion** | `Student` depends on the `LibraryResource` abstraction, not on `Book`, `Journal`, or any concrete class. |

---

## 📐 UML Class Diagram

![UML Class Diagram](UML_Class_Diagram.png)

### Diagram Description

```
                        ┌─────────────────────────────┐
                        │    <<interface>>             │
                        │    LibraryResource           │
                        ├─────────────────────────────┤
                        │ + getTitle(): String         │
                        │ + getResourceType(): String  │
                        │ + isAvailable(): boolean     │
                        │ + markAsBorrowed(): void     │
                        │ + markAsReturned(): void     │
                        └──────────────┬──────────────┘
                                       │ implements
         ┌─────────────────────────────┼─────────────────────────────────┐
         │                             │                                 │
         │  ┌──────────────────────────┴───────────────────────────┐     │
         │  │            <<abstract>>                              │     │
  ┌──────┤  │        AbstractLibraryResource                      │     │
  │uses  │  ├──────────────────────────────────────────────────────┤     │
  │      │  │ - title: String                                     │     │
  │      │  │ - available: boolean                                │     │
  │      │  └──────────────────────────┬───────────────────────────┘     │
  │      │                             │ extends                        │
  │      │          ┌──────────┬───────┼───────┬──────────┐             │
  │      │          │          │       │       │          │             │
  │      │       ┌──┴──┐  ┌───┴──┐ ┌──┴───┐ ┌─┴────┐ ┌──┴────────┐   │
  │      │       │Book │  │Thesis│ │Capst.│ │Journ.│ │Newspaper  │   │
  │      │       └─────┘  └──────┘ └──────┘ └──────┘ └───────────┘   │
  │      │          │          │       │       │          │             │
  │      │       ┌──┴──────┐ ┌┴─────────┐ ┌───┴────┐                  │
  │      │       │AudioBook│ │InternetAcc│ │EJournal│                  │
  │      │       └─────────┘ └──────────┘  └────────┘                  │
  │      │                                                              │
┌─┴──────┴──────────────────────┐                                       │
│          Student               │                                       │
├────────────────────────────────┤                                       │
│ - studentId: String            │                                       │
│ - name: String                 │                                       │
│ - borrowedResources: List<>    │───────── depends on ─────────────────┘
├────────────────────────────────┤   (LibraryResource abstraction)
│ + borrowResource(): boolean    │
│ + returnResource(): boolean    │
│ + getBorrowedResources(): List │
└────────────────────────────────┘
```

---

## 📂 Project Structure

```
src/
└── library/
    ├── LibraryResource.java          # Interface (Abstraction)
    ├── AbstractLibraryResource.java   # Abstract base class
    ├── Book.java                      # Concrete resource
    ├── Thesis.java                    # Concrete resource
    ├── Capstone.java                  # Concrete resource
    ├── Journal.java                   # Concrete resource
    ├── Newspaper.java                 # Concrete resource
    ├── InternetAccess.java            # Concrete resource
    ├── AudioBook.java                 # Future resource type
    ├── EJournal.java                  # Future resource type
    ├── Student.java                   # High-level module (refactored)
    └── TestProgram.java               # Validation test program
```

---

## 🚀 How to Compile and Run

### Compile
```bash
javac -encoding UTF-8 -d out src/library/*.java
```

### Run the Test Program
```bash
java -cp out library.TestProgram
```

### Expected Output
```
=============================================================
   NEU Library System — Test Program
   Dependency Inversion Principle (DIP) Refactoring
=============================================================

TEST 1: Borrow existing resource types (Book, Thesis, etc.)
  ✓ PASS: Borrow Book
  ✓ PASS: Borrow Thesis
  ✓ PASS: Borrow Capstone
  ✓ PASS: Borrow Journal
  ✓ PASS: Borrow Newspaper
  ✓ PASS: Borrow Internet Access

TEST 2: Borrow NEW resource types (AudioBook, EJournal)
  ✓ PASS: Borrow AudioBook
  ✓ PASS: Borrow EJournal

...

=============================================================
   TEST SUMMARY
=============================================================
  Passed: 21
  Failed: 0
  Total : 21
  Result: ALL TESTS PASSED ✓
=============================================================
```

---

## 🔑 Key Design Decisions

1. **Strategy Pattern via Interface**: `LibraryResource` acts as the strategy interface, allowing the `Student` class to work polymorphically with any resource type.

2. **Abstract Base Class**: `AbstractLibraryResource` eliminates boilerplate code while still allowing each concrete resource to define its own `getResourceType()` and additional fields.

3. **Future-Proof**: To add a new resource (e.g., `DVD`, `Podcast`), simply:
   - Create a new class extending `AbstractLibraryResource`
   - Override `getResourceType()`
   - **No existing code needs to change** ✓

---

## 👤 Author

NEU Student — Lab Assignment 6: SOLID with Design Pattern
