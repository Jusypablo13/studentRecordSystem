# Student Record System v1.0

This is a student management system developed in Java that allows registering students, viewing grades, generating academic statistics, and performing personalized searches.

## Key Features
- **Student Registration**: Captures detailed information (personal and academic data).
- **Academic Management**: Calculates averages, identifies highest/lowest grades, and counts passing students.
- **Advanced Search**: Quickly locates students by name using a `HashMap`.

## Architecture and Object-Oriented Programming (OOP)
The project implements the fundamental pillars of OOP:
- **Inheritance**: A clear hierarchy: `Person` → `Student` → (`RegularStudent` / `ScholarshipStudent`).
- **Polymorphism**: Uses overloaded methods (`displayInfo`) and overridden methods (`getType`) to handle different behaviors depending on the student type.
- **Encapsulation**: Uses `private` modifiers and `getter/setter` methods to protect data integrity.
- **Recursion**: The calculation of the total sum of grades for the average is performed using a recursive method (`sumGrades`).

## How to Run the Project
To run the program, ensure you have Java installed (JDK 17 recommended) and execute the following commands in the project root:

1. **Compile**:
   ```bash
   mvn clean compile
   ```
2. **Run**:
   ```bash
   mvn exec:java -Dexec.mainClass="com.example.Main"
   ```

## Author
**José Pablo López**  
Student ID: **A01638911**
