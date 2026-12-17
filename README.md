# Parking Lot Management System

A Java console application that manages parking for bikes, cars and trucks, built with object-oriented programming.

## Features
- Park now or book for a later time
- 35 slots: 15 bike, 10 car, 10 truck
- Automatic slot allocation and ticket generation
- Fee calculation by vehicle type and duration
- Payment by MFS or bank
- Leave using a ticket ID, which frees the slot
- View available slots

## Parking Rates
| Vehicle | Rate per hour |
|---------|---------------|
| Bike    | Tk 50         |
| Car     | Tk 100        |
| Truck   | Tk 100        |

## OOP Concepts Used
Encapsulation, inheritance, abstraction, polymorphism, method overriding and method overloading.

## How to Run
Requires JDK 8 or later. From the folder containing the `.java` files:

```bash
javac *.java
java Main
```

## Limitations
- Data is lost when the program closes
- Payments are simulated, and account numbers are not validated
