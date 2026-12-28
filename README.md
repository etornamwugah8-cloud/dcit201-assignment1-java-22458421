\# DCIT 201: Programming I

\## Assignment 1: Object-Oriented Programming Principles in Java



\*\*Full Name:\*\* ETORNAM WUGAH



\*\*Student ID:\*\* 22458421



\*\*Academic Year:\*\* 2026/2027



\*\*Department:\*\* Computer Science, University of Ghana



\## Project Structure



This repository contains four questions covering the four fundamental principles of Object-Oriented Programming:



1\. Q1 - Encapsulation: Mobile Money Wallet

2\. Q2 - Inheritance: Transport Fares

3\. Q3 - Polymorphism: Staff Payroll

4\. Q4 - Abstraction: Student Notification Service



\## How to Run



Instructions and test outputs for each question will be added after implementation.



\## AI Usage Declaration



AI tools were used to explain programming concepts, clarify instructions and troubleshoot errors during development. All assignment code is written and understood by the student.


## Question 2: Inheritance (Transport Fares)

### Class Hierarchy

Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus

### Explanation of Inheritance

The Vehicle class is the parent class because it contains common attributes and methods shared by all vehicles. These include registration number, capacity, base fare, calculateFare(), and getDetails().

Trotro, Taxi, and IntercityBus inherit from Vehicle using the extends keyword. This avoids repeating common code in each subclass.

VipBus extends IntercityBus, meaning it indirectly inherits from Vehicle as well.

The subclasses override methods where necessary to provide their own behaviour. For example, Trotro calculates its fare using GH₵0.80 per kilometre, while Taxi adds a 20% increase when air-conditioned. VipBus charges 1.5 times the normal IntercityBus fare.

### Testing the final Method

I attempted to override the getRegistrationNumber() method in the Taxi class. However, the compiler produced the following error:

```text
Taxi.java:34: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
public final String getRegistrationNumber() {
                    ^
  overridden method is final
1 error

### Test Output

The VehicleTest class was used to test one object of each vehicle type for a 20 km trip.

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Madina to Circle
Fare for 20.0 km: GH₵21.00

Reg: GR-5678-24 | Capacity: 4 | A/C: Yes
Fare for 20.0 km: GH₵48.00

Reg: GW-9012-24 | Capacity: 45 | Company: STC
Fare for 20.0 km: GH₵50.00

Reg: GA-3456-24 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20.0 km: GH₵90.00