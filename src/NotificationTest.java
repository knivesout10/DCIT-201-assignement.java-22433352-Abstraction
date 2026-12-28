public class NotificationTest {

    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Lectures start on Monday."));
        service.add(new EmailNotification("ama@example.com",
                "Your semester registration is now open on the portal."));
        service.add(new PushNotification("tok_abc12345", "Quiz at 10am."));
        service.add(new SmsNotification("12345", "This one has a bad number."));
        service.add(new SmsNotification("0209876543", "Exam notice. ".repeat(15))); // 195 characters

        double total = service.sendAll();
        System.out.printf("%nTotal cost: GHS %.2f%n%n", total);

        service.scheduleAll("2027-01-11 08:00");
    }
}