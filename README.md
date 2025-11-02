# Scientific Calculator

A Java console application providing various mathematical operations with object-oriented programming structure.

## Description

This project implements a feature-rich scientific calculator using OOP principles with separate classes for different responsibilities. The application provides mathematical operations from basic arithmetic to advanced functions like factorials and prime number checking.

## Project Structure

The application is organized using object-oriented programming with the following classes:

- **Main.java**: Entry point of the application
- **Calculator.java**: Main controller that coordinates all operations
- **MathOperations.java**: Handles advanced mathematical calculations
- **BasicOperations.java**: Manages basic arithmetic operations
- **DisplayUtils.java**: Handles user interface and display operations

## Features

- **Addition of multiple numbers**: Sum any quantity of numbers
- **Factorial calculation**: Calculate n! for positive integers
- **Prime number verification**: Check if a number is prime
- **Multiplication tables**: Generate tables from 1 to 10
- **Power calculations**: Calculate base^exponent using simple loops
- **Basic arithmetic operations**: Addition, subtraction, multiplication, division

## Mathematical Functions

### Advanced Operations (MathOperations class)
- Multiple number addition with user-defined count
- Factorial calculation using simple loop implementation
- Prime number detection with basic algorithm
- Power calculation using iterative multiplication

### Basic Operations (BasicOperations class)
- Four basic arithmetic operations (+, -, *, /)
- Individual methods for each operation
- Division by zero protection

### Display Operations (DisplayUtils class)
- Interactive menu system
- Multiplication table generation (1-10)
- User feedback messages

## Requirements

- Java 8 or higher
- Command line interface

## How to Run

1. Ensure all Java files are in the same directory
2. Compile all classes:
   ```
   javac *.java
   ```

3. Run the application:
   ```
   java Main
   ```

4. Use the menu system to select desired operations

## Menu Options

1. Add multiple numbers
2. Calculate factorial
3. Check if number is prime
4. Display multiplication table
5. Calculate power
6. Basic operations (+, -, *, /)
0. Exit

## Usage Examples

```
Enter a positive integer: 5
5! = 120

Enter base number: 2
Enter exponent: 3
2 ^ 3 = 8

Enter first number: 15
Enter operator: *
Enter second number: 4
15 * 4 = 60
```

## Object-Oriented Design

This project demonstrates basic OOP concepts:
- **Encapsulation**: Each class has specific responsibilities
- **Composition**: Calculator class uses other service classes
- **Separation of Concerns**: Logic, display, and control are separated
- **Clean Architecture**: Easy to maintain and extend

## Error Handling

- Division by zero protection
- Negative number validation for specific operations
- Invalid operator detection
- Input validation for various functions

## Future Extensions

The modular design makes it easy to:
- Add new mathematical operations
- Implement different user interfaces
- Add data persistence
- Integrate with frameworks like Spring Boot

## Author

Nadir AMMI SAID

Created as a learning project to practice Java programming fundamentals including object-oriented programming, mathematical operations, and clean code architecture.