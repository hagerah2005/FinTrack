import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.UUID;

/**
 * Represents a financial budget with category, amount, date range, and status.
 * Supports tracking of remaining funds and automatic status updates based on dates and spending.
 */
public class Budget implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String budgetID = UUID.randomUUID().toString();
    private double totalAmount;
    private String category;
    private Date startDate;
    private Date endDate;
    private double remainingAmount;
    private String status = "In Progress";

    /**
     * Constructs a Budget object with the specified category, amount, and date range.
     *
     * @param category the category of the budget
     * @param amount   the total budget amount
     * @param start    the start date of the budget
     * @param end      the end date of the budget
     */
    public Budget(String category, double amount, Date start, Date end) {
        this.category = category;
        this.totalAmount = amount;
        this.startDate = start;
        this.endDate = end;
        this.remainingAmount = amount;
    }

    /**
     * Displays budget details to the console including ID, category, dates, remaining amount, and status.
     */
    public void display() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        System.out.println("ID: " + budgetID);
        System.out.println("Category: " + category);
        System.out.println("Total Amount: " + totalAmount);
        System.out.println("Start Date: " + sdf.format(startDate));
        System.out.println("End Date: " + sdf.format(endDate));
        System.out.println("Remaining Amount: " + remainingAmount);
        System.out.println("Status: " + status);
    }

    /**
     * Returns the category of the budget.
     *
     * @return the budget category
     */
    public String getCategory() {
        return category;
    }

    /**
     * Checks whether the remaining budget is greater than 0.
     *
     * @return true if within budget, false otherwise
     */
    public boolean isWithinBudget() {
        return remainingAmount > 0;
    }

    /**
     * Deducts an amount from the remaining budget if the budget is still in progress.
     *
     * @param amount the amount to extract
     */
    public void extractAmount(double amount) {
        if (status.equals("Failed") || status.equals("Completed")) return;
        remainingAmount -= amount;
    }

    /**
     * Returns the total amount allocated to the budget.
     *
     * @return the total budget amount
     */
    public double getTotalAmount() {
        return totalAmount;
    }

    /**
     * Returns the current status of the budget.
     *
     * @return the budget status
     */
    public String getStatus() {
        return status;
    }

    /**
     * Updates the budget status based on the current date and remaining funds.
     * Changes status to "Completed" if budget is within limits and ended,
     * or "Failed" if budget exceeded and ended.
     */
    public void updateBudgetStatus() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime endDateTime = endDate.toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDateTime();

        if (isWithinBudget() && status.equals("In Progress") && now.isAfter(endDateTime)) {
            status = "Completed";
        } else if (!isWithinBudget() && status.equals("In Progress") && now.isAfter(endDateTime)) {
            status = "Failed";
        }
    }

    /**
     * Returns the unique ID of the budget.
     *
     * @return the budget ID
     */
    public String getBudgetID() {
        return budgetID;
    }

    public void allocateAmount(double amount) {
        remainingAmount += amount;
        totalAmount+=amount;
    }
}
