
# Restaurant Ordering System

## Project Information

- Student: Kerem Kuru
- Student ID: 220303016
- Course: Advanced Object-Oriented Programming
- Project: Restaurant Ordering System (Project 1)
- Programming Language: Java 21
- Testing Framework: JUnit 5

## Project Overview

This project implements an object-oriented restaurant
ordering system that manages menu items, customers,
orders, and payments.

The main objective is to demonstrate object-oriented
programming concepts, SOLID principles, design patterns,
custom exception handling, and automated unit testing.

The project does not contain a main method, graphical
user interface, or interactive console application.
All application functionality is executed through tests.

## Features

- Create food, drink, and dessert items
- Manage restaurant menu items
- Register customer objects
- Create customer orders
- Add and remove items from orders
- Calculate order totals
- Cancel active orders
- Process cash and card payments
- Calculate change for cash payments
- Validate payment information
- Manage order states
- Handle invalid operations using custom exceptions

## Order Status

An order can have one of three states:

- ACTIVE: The order can be modified, paid, or cancelled.
- PAID: The order has been successfully paid.
- CANCELLED: The order has been cancelled.

Paid and cancelled orders cannot be modified or paid again.

## Design Patterns

### Strategy Pattern

The PaymentStrategy interface defines a common contract
for payment operations.

CashPayment and CardPayment implement different
payment rules through this interface.

New payment strategies can be introduced without
modifying the Order class.

### Simple Factory

MenuItemFactory centralizes the creation of Food,
Drink, and Dessert objects based on MenuItemType.

This separates object creation from the client code.

## SOLID Principles

| Principle | Implementation |
|---|---|
| SRP | Menu, Order, and Payment have separate responsibilities. |
| OCP | PaymentStrategy allows new payment implementations. |
| LSP | Food, Drink, and Dessert can substitute MenuItem. |
| ISP | PaymentStrategy exposes only the required payment operation. |
| DIP | Order depends on the PaymentStrategy abstraction. |

## Exception Handling

The project uses an abstract RestaurantException class
as the base of its custom unchecked exception hierarchy.

Custom exceptions include:

- InvalidMenuItemException
- InvalidCustomerException
- InvalidOrderException
- InvalidOrderStateException
- ItemNotFoundException
- DuplicateMenuItemException
- DuplicateOrderException
- OrderNotFoundException
- InvalidPaymentException
- InsufficientPaymentException

Invalid operations throw meaningful exceptions instead
of returning null or printing error messages.

## Project Structure

```text
KeremKuru-RestaurantOrderingSystem/
├── src/
│   ├── main/java/com/restaurant/
│   │   ├── model/
│   │   ├── exception/
│   │   ├── payment/
│   │   ├── factory/
│   │   └── service/
│   └── test/java/com/restaurant/
│       ├── model/
│       ├── exception/
│       ├── payment/
│       ├── factory/
│       ├── service/
│       └── integration/
├── run-tests.sh
├── .gitignore
└── README.md
```

## Requirements

- Java Development Kit (JDK) 21
- Bash
- curl
- Internet connection for the initial JUnit download

Maven and Gradle are not required.

## Running the Tests

Clone the repository:

```bash
git clone https://github.com/KeremKuru22/KeremKuru-RestaurantOrderingSystem.git
cd KeremKuru-RestaurantOrderingSystem
```

Make the test script executable:

```bash
chmod +x run-tests.sh
```

Run all tests:

```bash
./run-tests.sh
```

The script automatically downloads JUnit if necessary,
compiles the source code, compiles the test classes,
and executes the complete test suite.

## Test Results

| Test Class | Tests |
|---|---:|
| MenuItemTest | 6 |
| CustomerTest | 6 |
| OrderTest | 15 |
| MenuTest | 13 |
| OrderServiceTest | 22 |
| PaymentTest | 8 |
| CashPaymentTest | 9 |
| CardPaymentTest | 12 |
| OrderPaymentTest | 16 |
| OrderServicePaymentTest | 7 |
| MenuItemFactoryTest | 7 |
| RestaurantIntegrationTest | 6 |
| ExceptionHierarchyTest | 4 |
| EdgeCaseTest | 8 |
| Total | 139 |

### Latest Verified Results

- Tests found: 139
- Tests successful: 139
- Tests failed: 0
- Tests skipped: 0
- Test success rate: 100%

The tests cover valid operations, invalid inputs,
exception handling, payment rules, order states,
integration scenarios, and edge cases.

The test success rate does not represent measured
code coverage.

## Project Limitations

- The system uses in-memory data storage.
- Card payments are simulated.
- No real banking or payment gateway is connected.
- No database or user interface is included.
- Concurrent operations are outside the project scope.

## Version Control

Git and GitHub are used to maintain an incremental
development history with meaningful commit messages.


## UML Class Diagram

![Restaurant Ordering System UML](docs/restaurant-UML.png)

The diagram represents the final class structure,
inheritance relationships, payment strategies,
factory structure, and custom exception hierarchy.


## Author

Kerem Kuru

Computer Engineering

Istanbul Arel University

Advanced Object-Oriented Programming Final Project
