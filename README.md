# DCIT 201: Object-Oriented Programming Assignment 1

## Student Information

- **Name:** ETORNAM WUGAH
- **Student ID:** 22458421
- **Academic Year:** 2026/2027
- **Department:** Computer Science
- **University:** University of Ghana

## Project Structure

```text
dcit201-assignment1-java-22458421/
├── q1-encapsulation/
├── q2-inheritance/
├── q3-polymorphism/
├── q4-abstraction/
├── .gitignore
└── README.md
```

Each question has its own folder containing the Java classes and test files.

---

## Question 1: Encapsulation

### Mobile Money Wallet

I created a mobile money wallet system using encapsulation. The `MobileMoneyWallet` class stores details such as the owner's name, phone number, PIN, balance, daily withdrawal amount, and transaction count.

The fields are private so that they cannot be changed directly from other classes. Instead, the wallet provides methods for carrying out transactions.

The main methods are:

- `deposit()` to add money to the wallet.
- `withdraw()` to withdraw money.
- `transfer()` to send money to another wallet.
- `changePin()` to change the wallet PIN.

The constructor also checks that the phone number and PIN are valid.

### Why I Did Not Include `setBalance()` and `getPin()`

I did not include a `setBalance()` method because it would allow other classes to change the balance without following the wallet's transaction rules. This could bypass checks such as the daily withdrawal limit.

I also left out `getPin()` because the PIN is private information and should not be exposed to other classes.

If the balance were public, any class could change it directly, even without making a deposit or completing a valid transaction.

### Test Results

The tests covered deposits, withdrawals, transfers, PIN changes, wrong PINs, insufficient balances, and invalid deposit amounts.

```text
INITIAL WALLET:
Owner: Etornam Wugah | Phone: 024****567 | Balance: GHS 0.00 | Withdrawn Today: GHS 0.00 | Transactions: 0

AFTER DEPOSIT:
Owner: Etornam Wugah | Phone: 024****567 | Balance: GHS 1000.00 | Withdrawn Today: GHS 0.00 | Transactions: 1

AFTER WITHDRAWAL:
Owner: Etornam Wugah | Phone: 024****567 | Balance: GHS 800.00 | Withdrawn Today: GHS 200.00 | Transactions: 2

AFTER PIN CHANGE:
Owner: Etornam Wugah | Phone: 024****567 | Balance: GHS 800.00 | Withdrawn Today: GHS 200.00 | Transactions: 3

AFTER TRANSFER:
Owner: Etornam Wugah | Phone: 024****567 | Balance: GHS 500.00 | Withdrawn Today: GHS 200.00 | Transactions: 4

RECIPIENT WALLET:
Owner: Test Recipient | Phone: 020****567 | Balance: GHS 300.00 | Withdrawn Today: GHS 0.00 | Transactions: 1

WRONG PIN TEST: Incorrect PIN.
INSUFFICIENT BALANCE TEST: Insufficient balance.
INVALID DEPOSIT TEST: Deposit amount must be positive.
```

---

## Question 2: Inheritance

### Transport Fare System

For this question, I used inheritance to create a transport fare system. The different vehicles share some properties, so I placed those common properties in a parent class called `Vehicle`.

The `Vehicle` class contains the registration number, capacity, and base fare.

The child classes are:

- `Trotro`
- `Taxi`
- `IntercityBus`
- `VipBus`

`Trotro`, `Taxi`, and `IntercityBus` inherit directly from `Vehicle`, while `VipBus` inherits from `IntercityBus`.

Each vehicle type has its own way of calculating fares.

### Class Structure

```text
                 Vehicle
                    |
       ---------------------------
       |            |            |
     Trotro        Taxi      IntercityBus
                                |
                              VipBus
```

### Testing the `final` Keyword

I declared `getRegistrationNumber()` as a final method in the `Vehicle` class. When I tried to override it in `Taxi`, the compiler produced an error.

```text
Taxi.java:34: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

This shows that a final method cannot be overridden by a child class.

### Test Results

```text
TRANSPORT FARE CALCULATIONS
===========================
Trotro Fare: GH₵21.00
Taxi Fare: GH₵48.00
Intercity Bus Fare: GH₵50.00
VIP Bus Fare: GH₵90.00
```

---

## Question 3: Polymorphism

### Employee Payroll System

I created an employee payroll system to demonstrate polymorphism.

The `Employee` class is the parent class. The program also uses `HourlyEmployee`, `CommissionEmployee`, and `Intern` to represent different employee types.

### Method Overloading

I demonstrated compile-time polymorphism by overloading the `calculateBonus()` method. The method has different versions that accept different arguments.

Java determines which version to call based on the arguments passed to it.

### Method Overriding

I demonstrated runtime polymorphism through method overriding. Different employee types provide their own implementations of inherited methods.

I used an `Employee` array to store different employee objects. This allows Java to call the appropriate overridden method based on the actual object.

### Test Results

The program tests employee pay calculations, bonus calculations, and employee descriptions.

```text
STAFF PAYROLL
==============================
Staff ID: EMP001 | Name: Ama Mensah | Role: Salaried | Pay: GHS 5000.00
Staff ID: EMP002 | Name: Kojo Asare | Role: Hourly | Pay: GHS 4750.00
Staff ID: EMP003 | Name: Akua Boateng | Role: Commission | Pay: GHS 3500.00
Staff ID: EMP004 | Name: Yaw Owusu | Role: Intern | Pay: GHS 1200.00

TOTAL PAYROLL
GHS 14450.00

BONUS CALCULATIONS
Default 10% bonus: GHS 500.00
Custom 15% bonus: GHS 750.00

EMPLOYEE DESCRIPTIONS
Ama Mensah is on a fixed amount.
Kojo Asare worked 180.0 hours.
Akua Boateng made sales worth GHS 15000.0.
Yaw Owusu is on a fixed amount.
```

---

## Question 4: Abstraction

### Notification Service

For this question, I built a notification service that handles SMS, email, and push notifications.

I used an abstract class called `Notification` to hold the common information and methods shared by the different notification types.

### Notification Class

The `Notification` class contains the recipient and message fields. It also declares three abstract methods:

- `getChannel()`
- `isValidRecipient()`
- `getCost()`

The `send()` method handles the common sending process and checks whether the recipient is valid.

### Schedulable Interface

I created a `Schedulable` interface with a `schedule()` method. The SMS and email classes implement this interface so that their notifications can be scheduled.

### Notification Types

- **SmsNotification:** Checks Ghanaian phone numbers and charges GHS 0.05 for every 160 characters or part thereof.
- **EmailNotification:** Checks the email address and has no sending cost.
- **PushNotification:** Checks that the recipient token starts with `tok_` and has at least 12 characters. It has no sending cost.

### NotificationService

The `NotificationService` class uses an `ArrayList` to store notifications. It can add notifications, send them, calculate the total cost, and schedule valid notifications.

### Test Results

```text
SENDING NOTIFICATIONS
==============================
Channel: SMS | Recipient: 0241234567 | Message: Your account has been credited... | Cost: GHS 0.05
Channel: Email | Recipient: student@example.com | Message: Your assignment submission was... | Cost: GHS 0.00
Channel: Push Notification | Recipient: tok_1234567890 | Message: You have a new notification. | Cost: GHS 0.00
Failed to send: Invalid recipient.
Channel: SMS | Recipient: 0201234567 | Message: This is a very long SMS messag... | Cost: GHS 0.10

TOTAL NOTIFICATION COST: GHS 0.15

SCHEDULING NOTIFICATIONS
==============================
SMS to 0241234567 scheduled for 2027-01-05 09:00
Email to student@example.com scheduled for 2027-01-05 09:00
SMS to 0201234567 scheduled for 2027-01-05 09:00
```

### Testing the Abstract Class

I also tried creating an object directly from the abstract `Notification` class. Java rejected this because abstract classes cannot be instantiated directly. They are meant to be extended by other classes that provide implementations of their abstract methods.

---

## How to Run the Programs

Each question can be compiled and tested separately.

For example, to run Question 1:

```bash
cd q1-encapsulation
javac *.java
java MobileMoneyWalletTest
```

The test classes for the other questions are:

| Question | Test Class |
|---|---|
| Q1 | `MobileMoneyWalletTest` |
| Q2 | `VehicleTest` |
| Q3 | `PayrollTest` |
| Q4 | `NotificationTest` |

Run the commands from inside the corresponding question folder.

---

## AI Usage Declaration

I used AI tools to help me understand some of the OOP concepts, troubleshoot errors, and improve the documentation. I reviewed and tested the code as part of completing the assignment.