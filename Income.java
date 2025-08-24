import java.io.Serializable;
import java.util.UUID;

/**
 * Represents a user's income entry.
 * Contains information about the source and amount of income, and assigns a unique ID to each entry.
 */
public class Income implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String incomeID = UUID.randomUUID().toString();
    private String source;
    private double amount;

    /**
     * Constructs a new Income with the specified source and amount.
     *
     * @param source the source of the income (e.g., Salary, Freelance, etc.)
     * @param amount the amount of income
     */
    public Income(String source, double amount) {
        this.source = source;
        this.amount = amount;
    }

    /**
     * Displays the income details to the console.
     */
    public void display() {
        System.out.println("ID: " + incomeID);
        System.out.println("Source: " + source);
        System.out.println("Amount: " + amount);
    }

    /**
     * Gets the amount of the income.
     *
     * @return the income amount
     */
    public double getAmount() {
        return amount;
    }

    /**
     * Gets the unique ID of the income entry.
     *
     * @return the income ID
     */
    public String getIncomeID() {
        return incomeID;
    }
}
