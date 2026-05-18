public class Main {
    public static void main(String[] args) {
        // Feature toggle configuration
        FeatureToggle featureToggle = new FeatureToggle();
        featureToggle.setEmailNotificationEnabled(true);

        // Initialize the NotificationService with feature toggle
        NotificationService notificationService = new NotificationService(featureToggle);

        Contact contact = new Contact("kbtg@kampus.tech", "0812345678");
        Contact newContact = new Contact("new.member@tech.com", "0123456789") 

        // Send a notification
        notificationService.sendNotification("Hello, Java!", contact);
        notificationService.sendNotification("Hello, Java!", contact);
    }
}