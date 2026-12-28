// Name: ETORNAM WUGAH
// Student ID: 22458421
// Question 4: Abstraction

public class NotificationTest {

    public static void main(String[] args) {
        

        NotificationService service = new NotificationService();

        Notification sms = new SmsNotification(
            "0241234567",
            "Your account has been credited successfully."
        );

        Notification email = new EmailNotification(
            "student@example.com",
            "Your assignment submission was successful."
        );

        Notification push = new PushNotification(
            "tok_1234567890",
            "You have a new notification."
        );

        Notification invalidSms = new SmsNotification(
            "12345",
            "This message has an invalid recipient."
        );

        String longMessage = "This is a very long SMS message designed to test how the notification system calculates charges for messages exceeding one hundred and sixty characters. The message should cost more than one SMS unit.";

        Notification longSms = new SmsNotification(
            "0201234567",
            longMessage
        );

        service.add(sms);
        service.add(email);
        service.add(push);
        service.add(invalidSms);
        service.add(longSms);

        System.out.println("SENDING NOTIFICATIONS");
        System.out.println("==============================");

        double totalCost = service.sendAll();

        System.out.printf(
            "%nTOTAL NOTIFICATION COST: GHS %.2f%n",
            totalCost
        );

        System.out.println("\nSCHEDULING NOTIFICATIONS");
        System.out.println("==============================");

        service.scheduleAll("2027-01-05 09:00");
    }
}
