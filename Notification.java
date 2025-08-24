import java.io.Serializable;
import java.util.Date;
import java.util.UUID;

/**
 * Represents a notification for the user.
 * Contains a title, message, date, time, and a unique ID.
 */
public class Notification implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String notificationID = UUID.randomUUID().toString();
    private String message;
    private Date date;
    private String title;
    private String time;

    /**
     * Constructs a Notification with the specified message, date, title, and time.
     *
     * @param message the message content of the notification
     * @param date the date when the notification was generated
     * @param title the title or subject of the notification
     * @param time the time the notification was generated
     */
    public Notification(String message, Date date, String title, String time) {
        this.message = message;
        this.date = date;
        this.title = title;
        this.time = time;
    }

    /**
     * Returns the time the notification was generated.
     *
     * @return the time as a String
     */
    public String getTime() {
        return time;
    }

    /**
     * Returns the date of the notification.
     *
     * @return the date object representing when the notification occurred
     */
    public Date getDate() {
        return date;
    }

    /**
     * Displays the notification content to the console.
     */
    public void display() {
        System.out.println("You have a new notification");
        System.out.println("Title: " + title);
        System.out.println("Message: " + message);
    }
}
