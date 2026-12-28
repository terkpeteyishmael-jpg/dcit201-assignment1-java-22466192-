// Terkpetey Ishmael Teye
// ID; 22466192
// question 4
public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();
        
        SmsNotification sms1 = new SmsNotification(
                "0241234567",
                "Your examination results are now available. Please log in to the student portal to check your grades."
        );

        SmsNotification sms2 = new SmsNotification(
                "0249876543",
                "This is a very long SMS message designed to test the notification system and demonstrate how the system calculates charges for messages that exceed 160 characters. The university wishes you success in your academic journey."
        );

        
        EmailNotification email = new EmailNotification(
                "student@gmail.com",
                "The faculty meeting will take place on Monday at 10 AM."
        );

        
        PushNotification push = new PushNotification(
                "tok_1234567890",
                "You have received a new announcement from your faculty."
        );

        
        SmsNotification invalidSms = new SmsNotification(
                "12345",
                "This notification has an invalid phone number."
        );

        
        service.add(sms1);
        service.add(sms2);
        service.add(email);
        service.add(push);
        service.add(invalidSms);

        
        double totalCost = service.sendAll();

        
        System.out.println("\nTotal Notification Cost: GHS "
                + String.format("%.2f", totalCost));

        
        service.scheduleAll("2027-01-05 09:00 AM");
    }
}