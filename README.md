#  Student Record Management System (Java CLI)

A simple command-line (CLI) application built in Java to manage student records. This project demonstrates core Java OOP concepts and the use of an `ArrayList` for CRUD (Create, Read, Update, Delete) operations.

##  Features

* **Create:** Add a new student (name, marks). A unique ID is auto-assigned.
* **Read:** View a list of all students (ID, name, marks).
* **Update:** Modify an existing student's record using their ID.
* **Delete:** Remove a student from the system using their ID.
* **Exit:** Safely terminates the program.

##  Tech Stack

* **Language:** Java
* **Core Tools:** `java.util.Scanner`, `java.util.ArrayList`

##  How to Run

1.  **Save the Code:**
    * Save the code as `StudentManagementSystem.java`.

2.  **Compile:**
    * Open your terminal and navigate to the file's directory.
    * Run: `javac StudentManagementSystem.java`

3.  **Run:**
    * Run: `java StudentManagementSystem`

4.  **Use the Menu:**
    * The console will display the menu (options 1-5).

##  Code Structure

* **`StudentManagementSystem` (Main Class):** Contains the `main` method, menu logic, and the `ArrayList` to manage all student data.
* **`Student` (Model Class):** The "blueprint" that defines a student with fields for `id`, `name`, and `marks`.
