# PaymentSystem

A simple Java payment system developed to practice Design Patterns.

## Technologies

- Java 21
- IntelliJ IDEA
- Git and GitHub

## Design Patterns

This project implements three Design Patterns:

- **Strategy:** allows different payment methods, such as PIX, credit card and boleto.
- **Singleton:** ensures that only one instance of `PaymentManager` exists.
- **Facade:** provides a simple interface to execute payment operations.
## Project Structure

```text
PaymentSystem/
├── src/
│   ├── facade/
│   │   └── PaymentFacade.java
│   ├── manager/
│   │   └── PaymentManager.java
│   ├── payment/
│   │   ├── PaymentStrategy.java
│   │   ├── PixPayment.java
│   │   ├── CardPayment.java
│   │   └── BoletoPayment.java
│   └── Main.java
└── README.md
```## How to Run

1. Clone this repository.
2. Open the project in IntelliJ IDEA.
3. Make sure Java 21 is installed.
4. Run the `Main.java` file.

## Payment Methods

The system currently supports three simulated payment methods:

- PIX
- Credit Card
- Boleto

The payment validation checks whether the payment amount is greater than zero.