# Java To-Do List (CLI)

## 📌 Project Overview
A command-line To-Do List application built in Java. This project was originally developed in Python and later translated to Java to practice Object-Oriented Programming (OOP) and File I/O operations. It allows users to manage daily tasks with persistent local storage.

## 🚀 Features
- **Add Task**: Create a new task with a description.
- **View Tasks**: Display all current tasks with a visual status indicator (✔ for done).
- **Mark as Done**: Update the status of a specific task.
- **Delete Task**: Remove a task from the list.
- **Persistent Storage**: Tasks are saved to a local text file (`tasks.txt`) so data is not lost when the program closes.

## 🛠️ Technologies & Concepts Used
- **Language**: Java
- **OOP**: Classes, Objects, Encapsulation (Getters/Setters)
- **Data Structures**: `ArrayList` for dynamic array management
- **File I/O**: `BufferedReader` and `BufferedWriter` for reading/writing to a text file
- **Exception Handling**: `try-catch` blocks for handling `NumberFormatException` and `IOException`
- **CLI**: `Scanner` for user input

## 🧠 What did I learn?
- **Python to Java Translation**: Adapted Python dictionaries to Java custom objects (`Task` class).
- **File Persistence**: Replaced Python's JSON module with native Java file reading/writing using a custom delimiter format.
- **Exception Safety**: Learned how to prevent the program from crashing when the user types a letter instead of a number.

## 💻 How to run the project

1. Make sure you have the Java Development Kit (JDK) installed.
2. Clone the repository:
   ```bash
