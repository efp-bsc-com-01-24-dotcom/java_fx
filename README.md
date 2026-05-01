# JavaFX Application

A simple JavaFX desktop application project.

## Prerequisites
- Java 11 or higher
- Maven 3.6+

## Project Structure
```
src/main/java/com/example/     - Java source files
  ├── App.java                  - Main application class
  └── MainController.java       - FXML controller
src/main/resources/com/example/ - Resources (FXML files, images, etc.)
  └── app.fxml                  - Main UI layout
```

## Running the Application

### Option 1: Using Maven
```bash
mvn clean javafx:run
```

### Option 2: Build and Run
```bash
mvn clean package
java -m javafx.graphics --add-modules javafx.controls,javafx.fxml -cp target/javafx-app-1.0.0.jar com.example.App
```

## Building
```bash
mvn clean install
```

## Dependencies
- JavaFX 21.0.1
- Maven Compiler Plugin 3.11.0
- JavaFX Maven Plugin 0.0.8

## Features
- Basic FXML UI with a label and button
- Simple event handling with button clicks
- Controller-based architecture for maintainability
