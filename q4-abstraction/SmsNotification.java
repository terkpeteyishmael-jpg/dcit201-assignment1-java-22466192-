// Terkpetey Ishmael Teye
// ID; 22466192
// question 4
public class SmsNotification extends Notification implements Schedulable {

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null
                && getRecipient().matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int length = getMessage().length();

        int blocks = (length + 159) / 160;

        return blocks * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        if (!isValidRecipient()) {
            return "Cannot schedule SMS: Invalid recipient.";
        }

        return "SMS to " + getRecipient()
                + " scheduled for " + dateTime;
    }
}