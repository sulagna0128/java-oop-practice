public class NotificationSystem {
    static abstract class Notification {
        abstract void send(String message);
    }

    static class EmailNotification extends Notification {
        @Override
        void send(String message) { System.out.println("Email: " + message); }
    }

    static class SmsNotification extends Notification {
        @Override
        void send(String message) { System.out.println("SMS: " + message); }
    }

    static class PushNotification extends Notification {
        @Override
        void send(String message) { System.out.println("Push: " + message); }
    }

    public static void main(String[] args) {
        Notification[] channels = {new EmailNotification(), new SmsNotification(), new PushNotification()};
        // The actual object determines which send method runs.
        for (Notification channel : channels) {
            channel.send("Your order has been shipped.");
        }
    }
}
