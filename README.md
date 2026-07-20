# MyContacts App

A Java-based **console-driven Contact Management System** developed using **Object-Oriented Programming (OOP)** principles, **Design Patterns**, and **Java Collections Framework**. The project is implemented incrementally through multiple use cases (UC1–UC12) to demonstrate real-world software design and clean coding practices.

## Project Overview

MyContacts App allows users to register, authenticate, manage personal profiles, create and organize contacts, perform advanced search and filtering operations, and categorize contacts using tags. The application follows modular architecture with proper separation of concerns and extensively uses object-oriented concepts and design patterns.

---

## Features

### User Management
- User Registration
- User Authentication
- User Profile Management
- Password Encryption
- Session Management

### Contact Management
- Create Person and Organization Contacts
- View Contact Details
- Edit Contacts
- Undo/Redo Contact Modifications
- Soft Delete and Hard Delete Contacts

### Bulk Operations
- Perform bulk operations on multiple contacts
- Composite Pattern implementation

### Search & Filtering
- Search contacts by:
    - Name
    - Phone Number
    - Email Address
    - Tags
- Advanced filtering
- Sorting by:
    - Name
    - Date Added
    - Frequently Contacted

### Tag Management
- Create Custom Tags
- Assign Multiple Tags to Contacts
- View Available Tags
- Shared Tag Instances using Flyweight Pattern

---

# Implemented Use Cases

## UC1 - User Registration
- Register new users
- Email validation using Regular Expressions
- Password validation
- Password hashing using MessageDigest
- Builder Pattern
- Factory Pattern

## UC2 - User Authentication
- Login using email and password
- Strategy Pattern for authentication
- Singleton Session Manager
- Optional for login handling

## UC3 - User Profile Management
- Update user profile
- Change password
- Update preferences
- Command Pattern implementation

## UC4 - Create Contact
- Create Person and Organization contacts
- Builder Pattern
- Factory Pattern
- UUID generation
- LocalDateTime timestamps

## UC5 - View Contact Details
- Display contact information
- Decorator Pattern
- Uppercase View
- Masked Email View

## UC6 - Edit Contact
- Update contact information
- Undo functionality
- Redo functionality
- Command Pattern
- Memento Pattern

## UC7 - Delete Contact
- Soft Delete
- Hard Delete
- Observer Pattern
- Contact lifecycle management

## UC8 - Bulk Operations
- Bulk Delete
- Bulk Tagging
- Composite Pattern
- Stream API

## UC9 - Search Contacts
- Search by Name
- Search by Phone
- Search by Email
- Search by Tags
- Specification Pattern
- Chain of Responsibility
- Predicate Interface

## UC10 - Advanced Filtering
- Filter by Tags
- Filter by Date Added
- Filter Frequently Contacted
- Sorting Strategies
- Composite Pattern
- Strategy Pattern
- Streams API

## UC11 - Create and Manage Tags
- Create custom tags
- View all tags
- Assign tags to contacts
- Flyweight Pattern
- HashSet for unique tags

## UC12 - Apply Tags to Contacts
- Assign multiple tags
- Contact-Tag Association
- Observer Pattern
- Bidirectional relationship management

---

# Object-Oriented Concepts Used

- Classes and Objects
- Encapsulation
- Inheritance
- Polymorphism
- Abstraction
- Composition
- Association
- Aggregation
- Interfaces
- Abstract Classes

---

# Design Patterns Implemented

| Use Case | Design Pattern |
|----------|----------------|
| UC1 | Builder Pattern, Factory Pattern |
| UC2 | Strategy Pattern, Singleton Pattern |
| UC3 | Command Pattern |
| UC4 | Builder Pattern, Factory Pattern |
| UC5 | Decorator Pattern |
| UC6 | Command Pattern, Memento Pattern |
| UC7 | Observer Pattern |
| UC8 | Composite Pattern |
| UC9 | Specification Pattern, Chain of Responsibility |
| UC10 | Composite Pattern, Strategy Pattern |
| UC11 | Flyweight Pattern |
| UC12 | Observer Pattern |

---

# Java Concepts Covered

- Object-Oriented Programming
- Exception Handling
- Java Collections Framework
- List
- Set
- HashSet
- HashMap
- UUID
- LocalDateTime
- LocalDate
- Optional
- Streams API
- Lambda Expressions
- Method References
- Predicate Interface
- Comparator
- Regular Expressions
- MessageDigest Password Hashing
- Defensive Copying
- JavaBeans Conventions

---

# Project Structure

```
src
├── main
│   └── java
│       └── com
│           └── bridgelabz
│               └── mycontactsapp
│                   ├── auth
│                   ├── builder
│                   ├── command
│                   ├── decorator
│                   ├── exception
│                   ├── factory
│                   ├── filter
│                   ├── model
│                   ├── observer
│                   ├── repository
│                   ├── search
│                   ├── service
│                   ├── session
│                   ├── tag
│                   ├── util
│                   └── Main.java
```

---

# Technologies Used

- Java 8+
- Maven
- IntelliJ IDEA
- Git
- GitHub

---

# Project Workflow

```
User Registration
        │
        ▼
User Authentication
        │
        ▼
Session Management
        │
        ▼
Profile Management
        │
        ▼
Contact Management
        │
        ├────────► View Contacts
        ├────────► Edit Contacts
        ├────────► Delete Contacts
        ├────────► Bulk Operations
        ├────────► Search Contacts
        ├────────► Filter Contacts
        └────────► Tag Management
```

---

# Learning Outcomes

This project demonstrates:

- Clean Object-Oriented Design
- Design Pattern Implementation
- Layered Architecture
- Repository and Service Pattern
- Java Collections Framework
- Java 8 Functional Programming
- Stream Processing
- Exception Handling
- Modular Application Development
- Console-Based Application Design

---

# Future Enhancements

- File Persistence (CSV, JSON, Database)
- Import and Export Contacts
- Contact Favorites
- Contact Photo Support
- Group Management
- Backup and Restore
- REST API Integration
- Graphical User Interface (JavaFX)

---

## Author

Developed as a Java Object-Oriented Programming project demonstrating software design principles, Java collections, design patterns, and modern Java programming practices.