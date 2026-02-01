# JavaFX To-Do List Application

A simple To-Do List application built with JavaFX and Maven.

## Prerequisites

- Java JDK 17 or higher
- Maven installed (`mvn` command available in terminal)

## Project Structure

- **src/main/java**: Source code
  - `com.todoapp.App`: Main entry point
  - `com.todoapp.TodoController`: Handles UI logic
  - `com.todoapp.TodoItem`: Data model
- **src/main/resources**: UI resources
  - `com/todoapp/todo_layout.fxml`: FXML layout file

## How to Run

1. Open a terminal in this directory.
2. Build and run the application using the JavaFX Maven plugin:
   ```bash
   mvn javafx:run
   ```

## Features

- **Add Task**: Type in the text field and press Enter or click "Add Task".
- **Complete Task**: Right-click a task and select "Toggle Complete".
- **Delete Task**: Right-click a task and select "Delete".
