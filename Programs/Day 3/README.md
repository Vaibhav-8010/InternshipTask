# Day 3 – Java Object-Oriented Programming (OOP)

## Overview
This project contains Java OOP practice programs and a menu-driven console-based Student Management Application for the Day 3 Java Full Stack Development internship task.

## Objectives
- Practise classes and objects.
- Use default, parameterized and overloaded constructors.
- Apply encapsulation using private fields and public getters/setters.
- Demonstrate inheritance through a common `Person` parent class.
- Demonstrate abstraction using an abstract class and abstract method.
- Demonstrate polymorphism through method overriding and a parent-class reference.
- Understand access modifiers.
- Demonstrate method overloading.

## Project structure
```text
Day3_Java_OOP_Practice/
├── Person.java
├── Student.java
├── Employee.java
├── StudentManager.java
├── StudentManagementApp.java
└── README.md
```

## Technologies
- Java and JDK
- Command Prompt / Terminal or an IDE such as IntelliJ IDEA or Eclipse
- No external libraries required

## Compile and run
Open a terminal in this folder and run:

```bash
javac *.java
java StudentManagementApp
```

Check Java installation with `java -version` and `javac -version`.

## Application features
1. Add a student with roll number, name, course, age and marks.
2. View all student records.
3. Search for a student by roll number.
4. Display an employee record to demonstrate inheritance and polymorphism.
5. Exit and display the number of student records.

## OOP concepts demonstrated

| Concept | Demonstration |
|---|---|
| Class and object | `Student`, `Employee`, `Person`; objects created in the app |
| Constructors | Default and parameterized constructors |
| Encapsulation | Private fields with public getters and setters |
| Inheritance | `Student extends Person`, `Employee extends Person` |
| Abstraction | Abstract class `Person` and abstract `displayDetails()` |
| Polymorphism | Overridden `displayDetails()`; `Person person = employee` |
| Access modifiers | `private` fields and `public` methods/classes |
| Method overloading | `Student` constructors and `updateAcademicDetails()` |
| Method overriding | `displayDetails()` in `Student` and `Employee` |

## Sample test flow
1. Run the application.
2. Choose `1` and enter:
   - Roll number: `101`
   - Name: `Amit Patil`
   - Course: `Computer Science`
   - Age: `20`
   - Marks: `85`
3. Choose `2` to view the student record.
4. Choose `3`, then enter `101` to search.
5. Choose `4` to display the Employee example.
6. Choose `5` to exit.

## Important note
Student records are held in an in-memory `ArrayList`. They are available while the program is running but are not saved permanently after it closes. Database connectivity is outside the scope of this Day 3 exercise.

## Learning outcome
I practised creating Java classes and objects, using constructors, protecting fields through encapsulation, reusing common properties through inheritance, and applying abstraction and polymorphism. I also used method overloading and built a simple menu-driven console application.
