# Academic Management System

A JavaFX desktop app for managing students and their grades. You log in, add students, record grades, view everyone in a table, and see a performance report with the class average, highest grade and lowest grade.

Group project for the **Advanced Programming** course at Umm Al-Qura University (Spring 2026), built by a team of four students.

![Login screen](screenshots/1-login.png)

## Features

- **Login screen** that checks the user name, ID and password, with clear error messages for empty or wrong input.
- **Dashboard** with buttons for every part of the app.
- **Add a new student** (ID and name) and save them to a file.
- **Add grades.** The app checks that the student exists before saving and can calculate the class average.
- **View students** in a table with ID, name and grade.
- **Performance report** showing total students, average, highest and lowest grade.
- **Input validation** on every form ("Please fill in all fields!", "Student ID not found").

## Screenshots

| Dashboard | Add student | Student saved |
|---|---|---|
| ![](screenshots/2-dashboard.png) | ![](screenshots/3-add-student.png) | ![](screenshots/4-student-saved.png) |

| Add grade | Performance report |
|---|---|
| ![](screenshots/5-add-grade.png) | ![](screenshots/6-report.png) |

## How it works

- Each screen is an FXML layout in `src/main/resources/com/mycompany/finaladvanpro/` with its own controller class. (The FXML files were rebuilt from the screenshots, because the originals weren't saved with the code.)
- `App.java` starts the app and switches between screens with `App.setRoot(...)`.
- Student data is stored in a plain text file, `students.txt`, one student per line: `ID,Name,Grade`.
- `ViewReportController` reads the file and calculates the statistics.

| File | What it does |
|---|---|
| `App.java` | Starts the app and switches screens |
| `PrimaryController.java` | Login screen |
| `SecondaryController.java` | Dashboard |
| `NewStudent.java` | Add a new student |
| `AddGradesController.java` | Save a grade and calculate the average |
| `ViewStudentsController.java` | Table of all students |
| `ViewReportController.java` | Performance report |
| `Student.java` | Student model (ID, name, grade) |

## Run it

Requirements: Java 17+ and Maven.

```bash
mvn clean javafx:run
```

Demo login: **Admin / 1001 / admin123**

## What I learned

- Building a desktop app with several screens and moving between them
- Event handling and input validation with clear error messages
- Reading and writing data with file I/O
- Showing data in a JavaFX `TableView` and calculating statistics from stored data

## Tools

Java · JavaFX · FXML · Scene Builder · Maven · NetBeans

## Team

Lamar Batouk and three teammates, Advanced Programming course, Umm Al-Qura University.

> The original login used the team's real student IDs. They were replaced with demo accounts before publishing.
