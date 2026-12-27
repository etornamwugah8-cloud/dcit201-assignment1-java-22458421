public class MobileMoneyWallet {
private final String ownerName;
private final String phoneNumber;
private String pin;
private double balance;
private double withdrawnToday;
private int transactionCount;

private static final double DAILY_LIMIT = 5000.0;

public MobileMoneyWallet(String ownerName, String phoneNumber, String pin) {

    if (ownerName == null || ownerName.isBlank()) {
        throw new IllegalArgumentException("Owner name cannot be empty.");
    }

    if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
        throw new IllegalArgumentException("Invalid Ghanaian phone number.");
    }

    if (pin == null || !pin.matches("\\d{4}")) {
        throw new IllegalArgumentException("PIN must contain exactly 4 digits.");
    }

    this.ownerName = ownerName;
    this.phoneNumber = phoneNumber;
    this.pin = pin;
    this.balance = 0.0;
    this.withdrawnToday = 0.0;
    this.transactionCount = 0;
}

public void deposit(double amount) {
    if (amount <= 0) {
        throw new IllegalArgumentException("Deposit amount must be positive.");
    }

    balance += amount;
    transactionCount++;
}

public void withdraw(double amount, String enteredPin) {
    if (amount <= 0) {
        throw new IllegalArgumentException("Withdrawal amount must be positive.");
    }

    if (enteredPin == null || !pin.equals(enteredPin)) {
        throw new SecurityException("Incorrect PIN.");
    }

    if (amount > balance) {
        throw new IllegalArgumentException("Insufficient balance.");
    }

    if (withdrawnToday + amount > DAILY_LIMIT) {
        throw new IllegalArgumentException("Daily withdrawal limit exceeded.");
    }

    balance -= amount;
    withdrawnToday += amount;
    transactionCount++;
}

public void transfer(MobileMoneyWallet recipient, double amount, String enteredPin) {
    if (recipient == null) {
        throw new IllegalArgumentException("Recipient wallet cannot be null.");
    }

    if (amount <= 0) {
        throw new IllegalArgumentException("Transfer amount must be positive.");
    }

    if (enteredPin == null || !pin.equals(enteredPin)) {
        throw new SecurityException("Incorrect PIN.");
    }

    if (amount > balance) {
        throw new IllegalArgumentException("Insufficient balance.");

    }
    if (recipient == this) {
    throw new IllegalArgumentException("Cannot transfer to the same wallet.");
}

    balance -= amount;
    recipient.balance += amount;

    transactionCount++;
    recipient.transactionCount++;
}

public void changePin(String oldPin, String newPin) {
    if (!pin.equals(oldPin)) {
        throw new SecurityException("Incorrect old PIN.");
    }

    if (newPin == null || !newPin.matches("\\d{4}")) {
        throw new IllegalArgumentException("New PIN must contain exactly 4 digits.");
    }

    if (pin.equals(newPin)) {
        throw new IllegalArgumentException("New PIN must be different from old PIN.");
    }

    pin = newPin;
    transactionCount++;
}

public String getOwnerName() {
    return ownerName;
}

public double getBalance() {
    return balance;
}

public double getWithdrawnToday() {
    return withdrawnToday;
}

public int getTransactionCount() {
    return transactionCount;
}

public String getMaskedPhoneNumber() {
    return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
}

@Override
public String toString() {
    return String.format(
        "Owner: %s | Phone: %s | Balance: GH₵%.2f | Withdrawn Today: GH₵%.2f | Transactions: %d",
        ownerName,
        getMaskedPhoneNumber(),
        balance,
        withdrawnToday,
        transactionCount
    );
}
}
