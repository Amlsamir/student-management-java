# student-management-java# Student Management System

A console-based Java application for managing student records, using JDBC and SQLite.

## Features
- Add a new student (name, email, major, GPA)
- Delete a student by ID
- Search students by name
- List all students
- Data is saved in a local SQLite database

## Technologies
- Java 21
- JDBC
- SQLite

## Project Structure
- `Student.java`: the student model
- `StudentDAO.java`: database operations
- `Main.java`: console menu

## How to Run
1. Install JDK 21 and download the `sqlite-jdbc` jars into a `lib` folder.
2. Compile:
   `javac -cp "lib/*" -d bin src/*.java`
3. Run:
   `java -cp "bin;lib/*" Main`
