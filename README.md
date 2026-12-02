# Test-Driven-Development

# Cab Invoice Generator – Test Driven Development (TDD)

## Project Description

The Cab Invoice Generator is a Java-based application developed using the **Test-Driven Development (TDD)** approach. The main purpose of this project is to calculate cab ride fares and generate monthly invoices for customers based on their ride history.

The application supports a subscription-based cab service where customers can book multiple rides and receive a consolidated invoice at the end of the month. The fare is calculated based on the distance travelled, journey time, and selected ride category.

The project follows the TDD methodology, where test cases are written first, followed by implementation of the required functionality and refactoring to improve code quality.

## Objectives

- To implement the Test-Driven Development approach in Java.
- To calculate fares for individual cab rides.
- To calculate the total fare for multiple rides.
- To generate detailed invoices containing total rides, total fare, and average fare.
- To retrieve customer ride details using a unique User ID.
- To support different ride categories such as Normal and Premium.

## Features

1. **Single Ride Fare Calculation:** Calculates the fare based on distance travelled and time taken, while considering the minimum fare.

2. **Multiple Ride Calculation:** Calculates the combined fare for multiple rides booked by a customer.

3. **Enhanced Invoice Generation:** Generates an invoice containing the total number of rides, total fare, and average fare per ride.

4. **User-Based Invoice Service:** Retrieves ride details from the repository using the customer's User ID and generates their invoice.

5. **Multiple Ride Categories:** Supports Normal and Premium rides, each with different per-kilometer rates, per-minute rates, and minimum fares.

6. **Input Validation:** Handles invalid ride details, such as negative distance, negative journey time, or a missing ride category.

## Technologies Used

- **Programming Language:** Java 8
- **Testing Framework:** JUnit 4
- **Build Tool:** Maven
- **IDE:** IntelliJ IDEA
- **Development Methodology:** Test-Driven Development (TDD)

## TDD Development Process

The project follows the three main stages of Test-Driven Development:

- **RED:** Write test cases for the required functionality and verify that they fail initially.
- **GREEN:** Implement the minimum required code to make the test cases pass.
- **REFACTOR:** Improve the code structure, readability, and maintainability without affecting existing test results.

This cycle is repeated for every new requirement.

## Project Modules

| Module | Description |
|---|---|
| Ride Management | Stores distance, time, and ride category. |
| Fare Calculation | Calculates individual and multiple ride fares. |
| Invoice Generation | Generates invoices with total and average fare. |
| Ride Repository | Stores and retrieves customer ride details. |
| Invoice Service | Connects the repository and invoice generator. |
| Unit Testing | Validates application functionality using JUnit. |

## Test Coverage

The JUnit test cases validate:

- Normal ride fare calculation.
- Minimum fare calculation.
- Multiple ride fare calculation.
- Enhanced invoice generation.
- User-based invoice generation.
- Premium ride fare calculation.
- Premium minimum fare calculation.
- Empty invoice generation.
- Invalid ride input validation.

## Expected Outcome

The application successfully calculates individual and multiple cab ride fares and generates customer invoices based on their ride history. It demonstrates the practical implementation of Test-Driven Development, modular Java programming, and unit testing using JUnit.

## Conclusion

This project provides practical experience in implementing the Test-Driven Development methodology using Java. It demonstrates how writing test cases before implementation helps validate functionality, identify errors early, and maintain reliable and well-structured code.
