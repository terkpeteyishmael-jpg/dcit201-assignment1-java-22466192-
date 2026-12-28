// Terkpetey Ishmael Teye
// ID; 22466192
// question 4
import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    private List<Notification> notifications;

    public NotificationService() {
        notifications = new ArrayList<>();
    }

    // Add a notification to the list
    public void add(Notification notification) {
        notifications.add(notification);
    }

    // Send all notifications and calculate total cost
    public double sendAll() {

        double totalCost = 0.0;

        System.out.println("\n========== NOTIFICATION REPORT ==========");

        for (Notification notification : notifications) {

            System.out.println(notification.send());

            if (notification.isValidRecipient()) {
                totalCost += notification.getCost();
            }
        }

        return totalCost;
    }

    // Schedule only valid notifications that implement Schedulable
    public void scheduleAll(String dateTime) {

        System.out.println("\n========== SCHEDULE REPORT ==========");

        for (Notification notification : notifications) {

            if (notification.isValidRecipient()
                    && notification instanceof Schedulable) {

                Schedulable schedulable = (Schedulable) notification;

                System.out.println(schedulable.schedule(dateTime));
            }
        }
    }
}