# Day 4 – Java Collections and Data Processing

## Overview
This project is a simple menu-driven Student Data Processing Application created for the Day 4 Java Full Stack Development internship task. It uses `ArrayList` and `HashMap` to store and search student records. It also demonstrates sorting, exception handling, basic file handling and a simple Java Stream operation.

## Features
1. Add a student record.
2. View all student records.
3. Search a student by ID.
4. Search a student by name.
5. Sort records by name.
6. Sort records by marks (highest first).
7. Save records to a text file.
8. Load saved records when the program starts.

## Technologies
- Java
- JDK
- Java Collections Framework
- Command Prompt / Terminal or an IDE such as VS Code or IntelliJ IDEA

No external libraries are required.

## Project structure

```text
Day4_Java_Collections_Practice/
├── Student.java
├── StudentDataApp.java
└── README.md
```

## How to compile and run

Open a terminal in the project folder.

Check Java:
```bash
java -version
javac -version
```

Compile:
```bash
javac *.java
```

Run:
```bash
java StudentDataApp
```

## Concepts demonstrated

| Topic | Where it is used |
|---|---|
| Arrays | `String[] values` is used when reading a comma-separated file line |
| Strings | Student names and file records |
| ArrayList | Stores the list of student records |
| HashMap | Stores students using ID as the key for quick lookup |
| Exception handling | Handles invalid number input and file errors |
| File handling | Reads and writes records in `students.txt` |
| Java Streams | Uses `stream()`, `filter()` and `forEach()` |
| Sorting | Uses `Comparator` to sort by name and marks |

## Sample test

Add three records, for example:

| ID | Name | Marks |
|---:|---|---:|
| 101 | Amit | 78 |
| 102 | Priya | 92 |
| 103 | Rahul | 65 |

Then try:
- View all students.
- Search by ID `102`.
- Search by name `Amit`.
- Sort by name.
- Sort by marks.
- Save and exit.
- Run the application again to check that the saved records are loaded.

## File storage note
The application saves records in a local text file named `students.txt` in the working directory. This is basic file handling for practice, not a database. The file is created when records are saved.

## Learning outcome
I practised storing and processing student records using Java collections. I used an `ArrayList` to maintain records and a `HashMap` to search using student ID. I also practised searching by name, sorting records, handling invalid input, reading and writing a text file, and using a basic Stream operation.
