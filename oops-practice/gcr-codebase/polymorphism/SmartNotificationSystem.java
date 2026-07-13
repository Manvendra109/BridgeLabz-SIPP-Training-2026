public class SmartNotificationSystem {
    static class Notification {
        protected final String recipientName;
        protected final String message;

        Notification(String recipientName, String message) {
            this.recipientName = recipientName;
            this.message = message;
        }

        public void sendNotification() {
            System.out.println("Sending notification to " + recipientName + ": " + message);
        }
    }

    static class EmailNotification extends Notification {
        EmailNotification(String recipientName, String message) {
            super(recipientName, message);
        }

        @Override
        public void sendNotification() {
            System.out.println("Email sent to " + recipientName + " with body: " + message);
        }
    }

    static class SMSNotification extends Notification {
        SMSNotification(String recipientName, String message) {
            super(recipientName, message);
        }

        @Override
        public void sendNotification() {
            System.out.println("SMS sent to " + recipientName + ": " + message);
        }
    }

    static class PushNotification extends Notification {
        PushNotification(String recipientName, String message) {
            super(recipientName, message);
        }

        @Override
        public void sendNotification() {
            System.out.println("Push notification sent to " + recipientName + ": " + message);
        }
    }

    public static void main(String[] args) {
        Notification[] notifications = {
                new EmailNotification("Asha", "Your invoice is ready."),
                new SMSNotification("Rohit", "Your OTP is 482911."),
                new PushNotification("Meera", "Your order has been shipped.")
        };

        for (Notification notification : notifications) {
            notification.sendNotification();
        }
    }
}