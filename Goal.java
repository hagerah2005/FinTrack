import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.UUID;

/**
 * Represents a financial goal set by the user.
 * Includes details like target amount, current saved amount, progress, due date, and completion status.
 */
public class Goal implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String goalID = UUID.randomUUID().toString();
    private String title;
    private double currentAmount = 0;
    private double targetAmount;
    private double progress = 0;
    private Date dueDate;
    private Boolean isCompleted = false;
    private Boolean dueDatePassed = false;
    private String status = "Incomplete";

    /**
     * Constructs a new Goal with the specified title, target amount, and due date.
     *
     * @param title        the title of the goal
     * @param targetAmount the target amount to reach
     * @param dueDate      the due date to complete the goal
     */
    public Goal(String title, double targetAmount, Date dueDate) {
        this.title = title;
        this.targetAmount = targetAmount;
        this.dueDate = dueDate;
    }

    /**
     * Displays the goal details to the console.
     */
    public void display() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        System.out.println("ID: " + goalID);
        System.out.println("Title: " + title);
        System.out.println("Current Amount: " + currentAmount);
        System.out.println("Target Amount: " + targetAmount);
        System.out.println("Due Date: " + sdf.format(dueDate));
        System.out.println("Progress: " + progress);
        System.out.println("Status: " + status);
    }

    /**
     * Updates the status of the goal based on whether the due date has passed.
     * If the due date is passed and the goal is not completed, status becomes "Expired".
     */
    public void updateStatus() {
        LocalDateTime now = LocalDateTime.now();
        if (now.isAfter(dueDate.toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDateTime())) {
            dueDatePassed = true;
            status = "Expired";
        }
    }

    /**
     * Allocates a specified amount towards the goal.
     * Updates progress and status accordingly.
     *
     * @param amount the amount to add to the current saved amount
     */
    public void allocateAmount(double amount) {
        updateStatus();
        if (isCompleted) {
            System.out.println("Goal is completed");
            return;
        }
        if (dueDatePassed) {
            System.out.println("Goal is expired");
            return;
        }

        currentAmount += amount;
        progress = (currentAmount / targetAmount) * 100;
        if (currentAmount >= targetAmount) {
            isCompleted = true;
            System.out.println("Goal is completed");
            progress = 100;
            status = "Completed";
        }
    }

    /**
     * Gets the unique ID of the goal.
     *
     * @return the goal ID
     */
    public String getGoalID() {
        return goalID;
    }

    /**
     * Gets the current status of the goal.
     *
     * @return the goal status (e.g., Incomplete, Completed, Expired)
     */
    public String getStatus() {
        return status;
    }

    /**
     * Gets the current saved amount towards the goal.
     *
     * @return the current amount
     */
    public double getCurrentAmount() {
        return currentAmount;
    }
}
