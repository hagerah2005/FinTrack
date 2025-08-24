import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * The Notifier class is responsible for managing and sending notifications to users.
 * It supports attaching and detaching users and checking if any notification's due date has passed.
 */
public class Notifier {
    private List<UserAccount> users = new ArrayList<>();

    /**
     * Attaches a user to the notifier so they can receive notifications.
     *
     * @param user the user to attach
     */
    public void attachUser(UserAccount user) {
        users.add(user);
    }

    /**
     * Detaches a user from the notifier.
     *
     * @param user the user to detach
     */
    public void detachUser(UserAccount user) {
        users.remove(user);
    }

    /**
     * Sends a notification by displaying it on the console.
     *
     * @param notification the notification to send
     */
    public void sendNotification(Notification notification) {
        System.out.println("----------------------------------");
        notification.display();
        System.out.println("----------------------------------");
    }

    /**
     * Checks notifications of the current user (from FinTrack.currentUser) and
     * sends any that are past due.
     * This method is currently limited to notifying only the current user for demonstration purposes.
     */
    public void notifyAllUsers() {
        UserAccount currentUser = FinTrack.currentUser;

        for (UserAccount user : users) {
            if (user.equals(currentUser)) {
                List<Notification> notifications = user.getNotificationList();
                List<Notification> expiredNotifications = new ArrayList<>();

                for (Notification n : notifications) {
                    Date date = n.getDate();
                    String time = n.getTime();
                    LocalDateTime now = LocalDateTime.now();

                    // Combine date and time into a single string and parse it
                    String dueDateStr = new SimpleDateFormat("yyyy-MM-dd").format(date) + " " + time;
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
                    LocalDateTime dueDate = LocalDateTime.parse(dueDateStr, formatter);

                    if (now.isAfter(dueDate)) {
                        sendNotification(n);
                        expiredNotifications.add(n);
                    }
                }

                // Remove all expired notifications
                notifications.removeAll(expiredNotifications);
                return;
            }
        }
    }
}
