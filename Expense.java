import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

/**
 * Represents an expense entry in a user's account.
 * Stores information such as title, amount, date, and payment method.
 */
public class Expense implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String expenseID = UUID.randomUUID().toString();

    private String title;
    private double amount;
    private Date date;
    private String paymentMethod;

    /**
     * Constructs a new Expense with the specified details.
     *
     * @param title          the title or category of the expense
     * @param amount         the amount of the expense
     * @param date           the date the expense occurred
     * @param paymentMethod  the method of payment used
     */
    public Expense(String title, double amount, Date date, String paymentMethod) {
        this.title = title;
        this.amount = amount;
        this.date = date;
        this.paymentMethod = paymentMethod;
    }

    /**
     * Displays the expense details to the console.
     */
    void display() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        System.out.println("ID: " + expenseID);
        System.out.println("Category: " + title);
        System.out.println("Amount: " + amount);
        System.out.println("Date: " + sdf.format(date));
        System.out.println("Payment Method: " + paymentMethod);
    }

    /**
     * Gets the unique ID of the expense.
     *
     * @return the expense ID
     */
    public String getExpenseID() {
        return expenseID;
    }

    /**
     * Gets the title or category of the expense.
     *
     * @return the expense title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Adds the specified amount to the existing expense amount.
     *
     * @param am the amount to add
     */
    public void setAmount(double am) {
        this.amount += am;
    }

    /**
     * Sets the date of the expense.
     *
     * @param d the new date
     */
    public void setDate(Date d) {
        this.date = d;
    }

    /**
     * Sets the payment method for the expense.
     *
     * @param pm the new payment method
     */
    public void setPaymentMethod(String pm) {
        this.paymentMethod = pm;
    }

    /**
     * Gets the amount of the expense.
     *
     * @return the amount
     */
    public double getAmount() {
        return amount;
    }
}
