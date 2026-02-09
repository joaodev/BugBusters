# BugBusters

## Description

BugBusters is a Java project designed to test and improve your coding skills by troubleshooting bugs in a data retention application. This project simulates real-world scenarios where you need to identify and fix errors in code logic, handle exceptions properly, and optimize memory management. It's inspired by concepts frequently tested in technical interviews at top tech companies.

The program allows users to memorize and manipulate three types of data: booleans, numbers, and words. It supports various operations like adding elements, performing logical operations, sorting, searching, and file I/O.

## Prerequisites

- Java 11 or higher
- Gradle (wrapper included)

## Project Structure

The project is divided into four main stages:

1. **Code Decipher**: Reformat the code according to Java coding conventions and familiarize yourself with the project structure.
2. **Bug Hunting**: Identify and fix logical bugs in the program's command processing.
3. **Handle Exceptions**: Add proper exception handling and meaningful error messages for various edge cases.
4. **Patch the Memory Drain**: Optimize memory management to prevent leaks and handle large datasets efficiently.

## How to Run

1. Clone or download the project.
2. Navigate to the project root directory.
3. Run the following command to build and test the project:

```bash
./gradlew build
```

4. To run the application:

```bash
./gradlew run
```

## Testing

The project includes comprehensive unit tests for each stage. Run the tests with:

```bash
./gradlew test
```

Test results can be found in `task/build/reports/tests/test/index.html`.

## Key Features

- **Data Memorization**: Store and manage boolean, numeric, and string data.
- **Operations**: Support for logical operations (AND, OR, XOR for booleans), arithmetic operations, sorting, searching, and more.
- **File I/O**: Read from and write to files for data persistence.
- **Command-Line Interface**: Interactive menu-driven interface for user interaction.

## Learning Objectives

- Code refactoring and formatting
- Bug identification and fixing
- Exception handling
- Memory management optimization
- Unit testing
- Java best practices

## Links

- [Hyperskill Project Page](https://hyperskill.org/projects/369)
- [Java Code Conventions](https://www.oracle.com/technetwork/java/codeconventions-150003.pdf)

## Contributing

This is an educational project. Feel free to explore, modify, and learn from the code!
