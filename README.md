# Student Record Manager

A console application in Java for managing student records. You can add, view, search and delete students, and the records are saved to a file so they are still there the next time the program runs.

## Features

- Add, view all, search by ID and delete students from a menu
- Rejects duplicate IDs and marks outside 0-100 (custom `InvalidMarksException`)
- Saves records to `students.txt` when you exit
- Loads saved records at startup and skips damaged lines instead of crashing
- A background thread auto-saves the records every 30 seconds
- Handles wrong input, such as letters where a number is expected

## Concepts used

- **OOP:** abstract class `Person`, with `Student` and `Teacher` extending it; the `Gradable` interface; encapsulation with private fields and getters/setters
- **Collections:** `HashMap` keyed by student ID
- **Exception handling:** custom checked exception plus `try`/`catch` for bad input and bad file lines
- **File handling:** `FileWriter` and `Scanner` to save and load records as comma-separated lines
- **Multithreading:** a daemon `Thread` that auto-saves in the background

## How to run

1. Install Java (JDK).
2. Clone the repository: `git clone https://github.com/Akash-Raj-P/student-record-manager.git`
3. Open it in Eclipse and run `StudentApp.java`, or from the `src` folder run `javac *.java` and then `java StudentApp`.

## Author

Akash Raj P