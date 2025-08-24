import java.util.ArrayList;
import java.util.List;
import java.io.*;
import java.util.UUID;

/**
 * The UserAccount class represents a user in the system, maintaining details about their income,
 * expenses, goals, budgets, and notifications. It includes methods for managing these financial aspects
 * and calculating the user's balance.
 */
public class UserAccount implements Serializable {
    private static final long serialVersionUID = 1L;
    private String username;
    private String password;
    private String email;
    private final String userID = UUID.randomUUID().toString();

    private double balance = 0;

    private List<Income> incomeList = new ArrayList<>();
    private List<Expense> expenseList = new ArrayList<>();
    private List<Goal> goalList = new ArrayList<>();

    private List<Budget> budgetList = new ArrayList<>();
    private List<Notification> notificationList = new ArrayList<>();

    /**
     * Constructor to initialize the UserAccount object with username, password, and email.
     * The userID is automatically assigned with a unique value.
     *
     * @param username the username for the user
     * @param password the password for the user
     * @param email the email for the user
     */
    public UserAccount(String username, String password, String email) {
        this.username = username;
        this.password = password;
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getUserName() {
        return username;
    }

    public List<Notification> getNotificationList() {
        return notificationList;
    }

    /**
     * Adds a notification to the user's notification list.
     *
     * @param notification the notification to add
     */
    public void addNotification(Notification notification) {
        notificationList.add(notification);
    }

    public void addIncome(Income income) {
        incomeList.add(income);
    }

    public void addExpense(Expense expense) {
        expenseList.add(expense);
    }

    public List<Expense> getExpenseList() {
        return expenseList;
    }

    public void addGoal(Goal goal) {
        goalList.add(goal);
    }

    public List<Goal> getGoalList() {
        return goalList;
    }

    /**
     * Updates the balance by calculating the difference between total income and expenses,
     * then subtracting the amounts related to budgets and goals.
     */
    public void updateBalance() {
        double totalIncome = getIncomeAmount();
        double totalExpense = getExpenseAmount();
        balance = totalIncome - totalExpense;
        balance -= getBudgetAmount();
        balance -= getGoalAmount();
    }

    /**
     * Calculates the total amount allocated to active budgets.
     *
     * @return the total amount of active budgets
     */
    public double getBudgetAmount() {
        double totalBudgetAmount = 0;
        for (Budget budget : budgetList) {
            if (budget.getStatus().equals("In Progress")) {
                totalBudgetAmount += budget.getTotalAmount();
            }
        }
        return totalBudgetAmount;
    }

    /**
     * Calculates the total amount of incomplete goals that have an allocated amount.
     *
     * @return the total amount of incomplete goals
     */
    public double getGoalAmount() {
        double totalGoalAmount = 0;
        for (Goal g : goalList) {
            if (g.getStatus().equals("Incomplete")) {
                totalGoalAmount += g.getCurrentAmount();
            }
        }
        return totalGoalAmount;
    }

    public double getBalance() {
        return balance;
    }

    /**
     * Updates the status of all goals, checking if they are completed or expired.
     */
    public void updateGoalsStatus() {
        for (Goal goal : goalList) {
            goal.updateStatus();
        }
    }

    /**
     * Updates the status of all budgets, checking if they are within the given conditions.
     */
    public void updateBudgetsStatus() {
        for (Budget budget : budgetList) {
            budget.updateBudgetStatus();
        }
    }

    public List<Budget> getBudgetList() {
        return budgetList;
    }

    public List<Income> getIncomeList() {
        return incomeList;
    }

    public void addBudget(Budget budget) {
        budgetList.add(budget);
    }

    /**
     * Calculates the total amount of income across all income sources.
     *
     * @return the total income
     */
    public double getIncomeAmount() {
        double totalIncome = 0;
        for (Income income : incomeList) {
            totalIncome += income.getAmount();
        }
        return totalIncome;
    }

    /**
     * Calculates the total amount of expenses across all expenses.
     *
     * @return the total expense
     */
    public double getExpenseAmount() {
        double totalExpense = 0;
        for (Expense expense : expenseList) {
            totalExpense += expense.getAmount();
        }
        return totalExpense;
    }
}
