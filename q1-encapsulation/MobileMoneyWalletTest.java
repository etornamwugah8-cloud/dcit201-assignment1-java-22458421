public class MobileMoneyWalletTest {

    public static void main(String[] args) {

        MobileMoneyWallet wallet = new MobileMoneyWallet(
            "Etornam Wugah",
            "0241234567",
            "1234"
        );

        System.out.println("INITIAL WALLET:");
        System.out.println(wallet);

        wallet.deposit(1000.00);

        System.out.println("\nAFTER DEPOSIT:");
        System.out.println(wallet);

        wallet.withdraw(200.00, "1234");

System.out.println("\nAFTER WITHDRAWAL:");
System.out.println(wallet);

wallet.changePin("1234", "5678");

System.out.println("\nAFTER PIN CHANGE:");
System.out.println(wallet);

MobileMoneyWallet recipient = new MobileMoneyWallet(
    "Test Recipient",
    "0201234567",
    "4321"
);

wallet.transfer(recipient, 300.00, "5678");

System.out.println("\nAFTER TRANSFER:");
System.out.println(wallet);

System.out.println("\nRECIPIENT WALLET:");
System.out.println(recipient);
    
    try {
    wallet.withdraw(100.00, "0000");
} catch (SecurityException e) {
    System.out.println("\nWRONG PIN TEST: " + e.getMessage());
}

try {
    wallet.withdraw(1000.00, "5678");
} catch (IllegalArgumentException e) {
    System.out.println("\nINSUFFICIENT BALANCE TEST: " + e.getMessage());
}

try {
    wallet.deposit(-50.00);
} catch (IllegalArgumentException e) {
    System.out.println("\nINVALID DEPOSIT TEST: " + e.getMessage());
}
}
}