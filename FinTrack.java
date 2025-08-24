import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Date;
import java.text.ParseException;
import java.util.*;

/**
 *
 * FinTrack is a budgeting software that helps users manage their finances by tracking incomes, expenses,
 * setting goals and budgets, and receiving notifications and reminders.
 *
 */
public class FinTrack {
    static DataBaseHandler db = new DataBaseHandler();
    static Notifier notifier = new Notifier();

    public static UserAccount currentUser = null;
    /**
     * The main method serves as the entry point of the FinTrack application. It handles user login/signup
     * and displays the main menu with options to interact with the software.
     *
     *
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<UserAccount> users=db.getUsersList();
        for(UserAccount u:users){
            notifier.attachUser(u);
        }
        System.out.println("===========Welcome to FinTrack! Your personal budgeting software===========");
        boolean logedin =false;

        while(!logedin) {
            System.out.println("1. Sign up");
            System.out.println("2. Login");
            System.out.println("Please select an option:");
            String choice =scanner.nextLine();

            switch (choice) {
                case "1":
                    boolean success =signUp();
                    if (success){
                        logedin=true;
                        notifier.attachUser(currentUser);
                        notifier.notifyAllUsers();
                    }
                    break;
                case "2":
                    if (login()!=null){
                    logedin=true;
                    notifier.notifyAllUsers();
                    }
                    break;
                default:
                    System.out.println("Invalid option. Enter 1 or 2. ");
            }}
        displayInfo();

        String option;
        while(true) {
            FinTrack.currentUser.updateGoalsStatus();
            FinTrack.currentUser.updateBalance();
            FinTrack.currentUser.updateBudgetsStatus();
            notifier.notifyAllUsers();
            System.out.println("-------------------------------------------------------");
            System.out.printf("%-30s %-30s %-30s\n",
                    "1.  Add an Income",
                    "2.  Track Incomes",
                    "3.  Remove an Income");

            System.out.printf("%-30s %-30s %-30s\n",
                    "4.  Budgeting and Analysis",
                    "5.  Set a Reminder",
                    "6.  Add an Expense");

            System.out.printf("%-30s %-30s %-30s\n",
                    "7.  Track Expenses",
                    "8.  Remove an Expense",
                    "9.  Set a Goal");

            System.out.printf("%-30s %-30s %-30s\n",
                    "10. View Goals",
                    "11. Remove a Goal",
                    "12. Allocate to a Goal");

            System.out.printf("%-30s %-30s %-30s\n",
                    "13. Display Information",
                    "14. Logout",
                    "15. Delete Account");

            System.out.println("Please select an option:");

            option=scanner.nextLine();
            switch (option) {
                case "1":
                    addIncome();
                    break;
                case "2":
                    trackIncomes();
                    break;
                case "3":
                    removeIncome();
                    break;
                case "4":
                    budgetMenu();
                    break;
                case "5":
                    setReminder();
                    break;
                case "6":
                    addExpense();
                    break;
                case "7":
                    displayExpenses();
                    break;
                case "8":
                    removeExpense();
                    break;
                case "9":
                    setGoal();
                    break;
                case "10":
                    viewGoals();
                    break;
                case "11":
                    removeGoal();
                    break;
                case "12":
                    allocateToGoal();
                    break;
                case "13":
                    displayInfo();
                    break;
                case "14":
                    System.out.println("Thank you for using FinTrack!");
                    db.updateUserBeforeExit();
                    return;
                case "15":
                    db.removeUser();
                    notifier.detachUser(FinTrack.currentUser);
                    System.out.println("Thank you for using FinTrack!");
                    return;
                default:
                    System.out.println("Invalid option. Enter a number between 1 and 15.");
            }
        }
    }
    /**
     *
     * DisplayInfo displays user's Balance, Total Income, Total Expense, Total allocated money
     * towards goals, money extracted for setting budget
     * **/

    public static void displayInfo(){
        System.out.println("-------------------------------------------------------");
        System.out.println("Your current balance is: "+FinTrack.currentUser.getBalance());
        System.out.println("Your Total Incomes: "+FinTrack.currentUser.getIncomeAmount());
        System.out.println("Your Total Expenses: "+FinTrack.currentUser.getExpenseAmount());
        System.out.println("Your Total allocated money towards Goals currently: "+FinTrack.currentUser.getGoalAmount());
        System.out.println("Your Total set money for Budgets: "+FinTrack.currentUser.getBudgetAmount());
        System.out.println("-------------------------------------------------------");
    }

    /**
     * Prompts the user to create a reminder by inputting a title, message, date, and time.
     * The method validates the date and time input formats, ensuring correctness before
     * creating a notification. Once successfully created, the reminder is added to the
     * current user's notification list.
     *
     */
    public static void setReminder() {
            Scanner scanner = new Scanner(System.in);
            String title, message, time;
            Date date = null;

            System.out.println("========== Set Reminder ==========");

            // Title
            System.out.print("Enter title: ");
            title = scanner.nextLine();

            // Message
            System.out.print("Enter message: ");
            message = scanner.nextLine();

            // Date
        System.out.print("Enter date (yyyy-MM-dd): ");
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        dateFormat.setLenient(false);
        while (true) {
            String dateStr = scanner.nextLine().trim();
            try {
                date = dateFormat.parse(dateStr);
                if (date.after(new Date())) {
                    break;  // Valid future date
                } else {
                    System.out.println("Date must be in the future.");
                }
            } catch (ParseException e) {
                System.out.println("Invalid date format. Please use yyyy-MM-dd.");
            }
            System.out.print("Enter date (yyyy-MM-dd): ");
        }


        // Time
            System.out.print("Enter time (HH:mm): ");
            SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm");
            time = scanner.nextLine();
            timeFormat.setLenient(false);
            while(true) {
                try {
                    timeFormat.parse(time);
                    break;
                } catch (ParseException e) {
                    System.out.println("Invalid time. Please enter a valid 24-hour time like 13:45.");
                    time=scanner.nextLine();
                }
            }

            // Confirmation (for testing)
            System.out.println("\nReminder set:");
            System.out.println("Title: " + title);
            System.out.println("Message: " + message);
            System.out.println("Date: " + new SimpleDateFormat("yyyy-MM-dd").format(date));
            System.out.println("Time: " + time);

            // You can now store this info in a Notification object or any relevant class
            Notification notification = new Notification(message, date, title, time);
            FinTrack.currentUser.addNotification(notification);
        }

    /**
     * Adds a new expense or updates an existing expense for the current user.
     * The method prompts the user to input details of the expense, validates
     * the inputs, and either updates an existing expense in the same category
     * or creates a new expense entry.
     *
     * The following steps are performed for adding or updating an expense:
     * 1. Prompts the user to input the category title. Ensures the title is non-empty.
     * 2. Prompts the user to input the expense amount. Validates that the value is a positive number.
     * 3. Prompts the user to input the expense date in "yyyy-MM-dd" format. Validates the date format.
     * 4. Prompts the user to input the payment method. Ensures the input is non-empty.
     *
     * If an expense with the same category title already exists, its details
     * (amount, date, payment method) are updated. Otherwise, a new expense is created
     * and added to the user's expense list.
     *
     * After updating or adding the expense, any associated budget category with the
     * matching title adjusts its available amount by deducting the expense amount.
     */

    public static void addExpense(){
            Scanner scanner = new Scanner(System.in);
            String title = "";
            double amount = 0;
            String dateStr = "";
            Date date = null;
            String paymentMethod = "";


            while (true) {
                System.out.print("Enter Category Title: ");
                title = scanner.nextLine().trim();
                if (!title.isEmpty()) break;
                System.out.println("Title cannot be empty.");
            }


            while (true) {
                System.out.print("Enter Amount: ");
                String amountInput = scanner.nextLine().trim();
                try {
                    amount = Double.parseDouble(amountInput);
                    if (amount > 0) break;
                    else System.out.println("Amount must be positive.");
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number format.");
                }
            }


        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        sdf.setLenient(false);
        Date today = new Date();


        while (true) {
            System.out.print("Enter Date (yyyy-MM-dd): ");
            dateStr = scanner.nextLine().trim();
            try {
                date = sdf.parse(dateStr);
                if (date.before(today)) {
                    break;  // valid past date
                } else {
                    System.out.println("Date must be in the past.");
                }
            } catch (Exception e) {
                System.out.println("Invalid date format.");
            }
        }


            while (true) {
                System.out.print("Enter Payment Method: ");
                paymentMethod = scanner.nextLine().trim();
                if (!paymentMethod.isEmpty()) break;
                System.out.println("Payment method cannot be empty.");
            }

            List<Expense> expenses=FinTrack.currentUser.getExpenseList();
            for(Expense e:expenses){
                if(e.getTitle().equals(title)){
                    e.setAmount(amount);
                    e.setDate(date);
                    e.setPaymentMethod(paymentMethod);
                    System.out.println("----------------------------------");
                    e.display();
                    System.out.println("----------------------------------");
                    List<Budget> budgets=FinTrack.currentUser.getBudgetList();
                    for(Budget b:budgets){
                        if(b.getCategory().equals(title)){
                            b.extractAmount(amount);
                        }
                    }
                    return;
                }
            }
            Expense expense=new Expense(title,amount,date,paymentMethod);
            System.out.println("----------------------------------");
            expense.display();
            System.out.println("----------------------------------");
            FinTrack.currentUser.addExpense(expense);
            List<Budget> budgets=FinTrack.currentUser.getBudgetList();
            for(Budget b:budgets){
                if(b.getCategory().equals(title)){
                    b.extractAmount(amount);
                }
            }
        }

    /**
     * Displays the list of expenses for the current user.
     *
     * If no expenses are found, a message indicating the absence of expenses
     * is printed to the console. Otherwise, the method prints a formatted
     * list of all expenses. Each expense entry is displayed with separators
     * for better readability.
     *
     * The following steps are performed:
     * 1. Retrieves the list of expenses from the current user's account.
     * 2. Checks if the list of expenses is empty.
     * 3. If the list is empty, prints "No expenses found."
     * 4. If the list is not empty, iterates through the expenses and calls
     *    each expense's display method to print its details.
     */

    public static void displayExpenses(){
            List<Expense> expenses=FinTrack.currentUser.getExpenseList();
            if(expenses.isEmpty()){
                System.out.println("No expenses found.");
            }else{
                System.out.println("========== Expenses List ==========");
                for(Expense e:expenses){
                    System.out.println("----------------------------------");
                    e.display();
                    System.out.println("----------------------------------");
                }
            }
        }

    /**
     * Removes an expense from the current user's expense list.
     *
     * This method prompts the user to input the ID of the expense they want to remove.
     * It validates the input to ensure it is not empty and attempts to match it with
     * an existing expense in the user's expense list by comparing the expense IDs.
     *
     * Steps performed:
     * 1. Calls the `displayExpenses` method to show all current expenses.
     * 2. Prompts the user to input a non-empty Expense ID.
     * 3. Iterates through the list of expenses to find a matching ID.
     * 4. If a match is found, the expense is removed from the list, and a confirmation message is displayed.
     * 5. If the input is not a valid number or no matching expense is found, appropriate messages are displayed.
     */

    public static void removeExpense(){
            displayExpenses();
            Scanner scanner = new Scanner(System.in);
            String ID = "";
            while (true) {
                System.out.print("Enter Expense ID: ");
                ID = scanner.nextLine().trim();
                if (!ID.isEmpty()) break;
                System.out.println("ID cannot be empty.");
            }
            List<Expense> expenses=FinTrack.currentUser.getExpenseList();
            for(Expense e:expenses){
                try {
                    if (e.getExpenseID().equals(ID)) {
                        expenses.remove(e);
                        System.out.println("Expense removed.");
                        return;
                    }
                }
                catch (NumberFormatException e1) {
                    System.out.println("Invalid number format.");
                    return;
                }
            }

            System.out.println("Expense not found.");
        }

    /**
     * Prompts the user to set a new financial goal by providing necessary details such as
     * title, target amount, and due date. Validates user inputs to ensure correctness
     * before creating the goal.
     *
     * The method performs the following steps:
     * 1. Prompts the user to input a non-empty title for the goal. Ensures the title is valid.
     * 2. Prompts the user to input a target amount. Ensures the amount is a positive number.
     * 3. Prompts the user to input a due date in "yyyy-MM-dd" format. Validates the format
     *    and ensures the date is not in the past.
     * 4. Creates a new Goal object with the provided details and adds it to the current user's
     *    list of goals.
     * 5. Displays the goal details upon successful creation.
     */

    public static void setGoal(){
            Scanner scanner = new Scanner(System.in);
            String title = "";
            double currentAmount = 0;
            double targetAmount = 0;
            Date dueDate = null;

            // Title input
            while (true) {
                System.out.print("Enter Goal Title: ");
                title = scanner.nextLine().trim();
                if (!title.isEmpty()) break;
                System.out.println("Title cannot be empty.");
            }

            // Target Amount input
            while (true) {
                System.out.print("Enter Target Amount: ");
                try {
                    targetAmount = Double.parseDouble(scanner.nextLine().trim());
                    if (targetAmount > 0) break;
                    System.out.println("Target amount must be positive and not less than current amount.");
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number format.");
                }
            }


            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            sdf.setLenient(false);
            LocalDateTime now = LocalDateTime.now();
            while (true) {
                System.out.print("Enter Due Date (yyyy-MM-dd): ");
                try {
                    dueDate = sdf.parse(scanner.nextLine().trim());
                    if (now.isAfter(dueDate.toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDateTime())) {
                        System.out.println("Due date cannot be in the past.");
                        continue;
                    }
                    break;
                } catch (Exception e) {
                    System.out.println("Invalid date format.");
                }
            }

            Goal goal=new Goal(title,targetAmount,dueDate);
            FinTrack.currentUser.addGoal(goal);
            System.out.println("----------------------------------");
            goal.display();
            System.out.println("----------------------------------");
        }

        public static void viewGoals(){
            List<Goal> goals=FinTrack.currentUser.getGoalList();
            if(goals.isEmpty()){
                System.out.println("No goals found.");
                return;
            }
            System.out.println("========== Goals List ==========");
            for(Goal g:goals){
                System.out.println("----------------------------------");
                g.display();
                System.out.println("----------------------------------");
            }
        }

        public static void removeGoal(){
        viewGoals();
        Scanner scanner = new Scanner(System.in);
            String ID = "";
            while (true) {
                System.out.print("Enter Goal ID: ");
                ID = scanner.nextLine().trim();
                if (!ID.isEmpty()) break;
                System.out.println("ID cannot be empty.");
            }
            List<Goal> goals=FinTrack.currentUser.getGoalList();
            for(Goal g:goals){
                try {
                    if (g.getGoalID().equals(ID)) {
                        goals.remove(g);
                        System.out.println("Goal removed.");
                        return;
                    }
                }
                catch (NumberFormatException e) {
                    System.out.println("Invalid number format.");
                    return;
                }
            }
            System.out.println("Goal not found.");
        }

    /**
     * Allocates a specified amount of money from the user's balance to a selected financial goal.
     *
     * The method performs the following steps:
     * 1. Displays the list of the user's current financial goals using the `viewGoals` method.
     * 2. Prompts the user to input a Goal ID and validates that the input is non-empty.
     * 3. Iterates through the user's goal list to find a matching Goal based on the provided ID.
     * 4. If a matching Goal is found and the user's current balance is greater than zero:
     *    - Prompts the user to input the amount to allocate to the Goal.
     *    - Validates the entered amount to ensure it is within the available balance.
     *    - Allocates the specified amount to the Goal and displays a confirmation message.
     * 5. Handles edge cases such as:
     *    - Invalid or empty inputs for the Goal ID or amount.
     *    - Insufficient funds in the user's balance.
     *    - Goal not found in the user's list.
     * 6. If the allocation is successful, the Goal is updated with the allocated amount.
     *
     * Error messages and validations guide the user through the process, ensuring that only valid
     * inputs are accepted.
     */
    public static void allocateToGoal(){
        viewGoals();
        Scanner scanner = new Scanner(System.in);
            String ID = "";
            while (true) {
                System.out.print("Enter Goal ID: ");
                ID = scanner.nextLine().trim();
                if (!ID.isEmpty()) break;
                System.out.println("ID cannot be empty.");
            }
            List<Goal> goals=FinTrack.currentUser.getGoalList();
            for(Goal g:goals){
                try {
                    if (g.getGoalID().equals(ID)) {
                        if(FinTrack.currentUser.getBalance()>0){
                            System.out.println("Enter amount to allocate to goal:");
                            try {
                                double amount = Double.parseDouble(scanner.nextLine().trim());
                                if (amount > FinTrack.currentUser.getBalance()) {
                                    System.out.println("Insufficient funds.");
                                    return;
                                }
                                else{
                                    g.allocateAmount(amount);
                                    System.out.println("Goal updated");
                                    return;
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid number format.");
                                return;
                            }
                        }
                        else{
                            System.out.println("Insufficient funds. Balance is: "+FinTrack.currentUser.getBalance());
                        }
                    }
                }
                catch (NumberFormatException e) {
                    System.out.println("Invalid number format.");
                    return;
                }
            }
            System.out.println("Goal not found.");

        }

    /**
     * Adds a new income entry for the current user.
     *
     * This method prompts the user to provide details about an income source and
     * its respective amount. The inputs are validated to ensure correctness
     * before saving the income. Once successfully created, the income entry is
     * added to the current user's list of incomes.
     *
     * The following steps are performed:
     * 1. Prompts the user to input an income source, ensuring it is not empty.
     * 2. Prompts the user to input the income amount. Verifies that the entered
     *    amount is a valid positive number.
     * 3. Creates a new Income object with the provided details.
     * 4. Adds the created Income object to the current user's income list.
     * 5. Displays a success message and the details of the created income.
     *
     * Error handling:
     * - Prompts the user again if the entered amount is invalid or less than
     *   or equal to zero.
     * - Displays appropriate error messages for invalid inputs.
     */

    public static void addIncome() {
        Scanner scanner = new Scanner(System.in);
        String source;
        double amount;

        System.out.println();

        System.out.print("Enter income source (e.g., salary, freelance): ");
        source = scanner.nextLine();

        System.out.print("Enter income amount: ");
        while (true) {
            try {
                amount = Double.parseDouble(scanner.nextLine());
                if (amount <= 0) {
                    System.out.println("Amount should be greater than zero. Try again.");
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid amount. Please enter a valid number.");
            }
        }

        Income newIncome = new Income(source, amount);
        FinTrack.currentUser.addIncome(newIncome);
        System.out.println("Income saved successfully!");
        System.out.println("----------------------------------");
        newIncome.display();
        System.out.println("----------------------------------");
    }

    /**
     * Displays the list of incomes for the current user.
     *
     * If no incomes are found, a message indicating the absence of incomes is printed to the console.
     * Otherwise, the method prints a formatted list of all incomes, using separators for
     * better readability.
     *
     * The following steps are performed:
     * 1. Retrieves the list of incomes from the current user's account.
     * 2. Checks if the list of incomes is empty.
     * 3. If the list is empty, prints "No incomes found."
     * 4. If the list is not empty, iterates through the incomes and calls
     *    each income's display method to print its details.
     */

    public static void trackIncomes() {
        List<Income> incomes = FinTrack.currentUser.getIncomeList();
        if (incomes.isEmpty()) {
            System.out.println("No incomes found.");
        } else {
            System.out.println("========== Incomes List ==========");
            for (Income i : incomes) {
                System.out.println("----------------------------------");
                i.display();
                System.out.println("----------------------------------");
            }
        }
    }

    /**
     * Removes an income entry from the current user's income list.
     *
     * This method allows the user to remove an existing income entry by providing its unique ID.
     * It validates the input and checks for a matching ID in the user's income list. If a match
     * is found, the corresponding income is removed.
     *
     * Steps performed:
     * 1. Retrieves and displays the current user's list of incomes by calling the `trackIncomes` method.
     * 2. Prompts the user to input an Income ID. Ensures the input value is not empty.
     * 3. Iterates through the income list to find a matching entry based on the provided ID:
     *    - If a match is found, the income is removed and a success message is printed.
     *    - If no match is found, a message indicating "Income not found" is displayed.
     * 4. Handles invalid input formats, such as non-numeric values for the income ID, by displaying an error message.
     *
     * Input validation:
     * - Ensures the entered ID is not empty.
     * - Checks that the input is a valid integer value.
     *
     * Edge cases handled:
     * - Empty income ID input.
     * - Invalid number format for the income ID.
     * - No income found matching the provided ID.
     */

    public static void removeIncome() {
        trackIncomes();
        Scanner scanner = new Scanner(System.in);
        String ID = "";
        while (true) {
            System.out.print("Enter Income ID: ");
            ID = scanner.nextLine().trim();
            if (!ID.isEmpty()) break;
            System.out.println("ID cannot be empty.");
        }
        List<Income> incomes = FinTrack.currentUser.getIncomeList();
        for(Income i:incomes){
            try{
             if(i.getIncomeID().equals(ID)){
                 incomes.remove(i);
                 System.out.println("Income removed.");
                 return;
               }
            }catch(NumberFormatException e){
                System.out.println("Invalid number format.");
                return;
            }
        }
        System.out.println("Income not found.");
    }

    /**
     * Displays a menu for managing budgets, allowing users to select options such as
     * adding, viewing, and removing budgets. Provides an interactive interface for
     * budgeting and analysis. The menu operates in a loop until the user chooses to
     * return to the main menu.
     *
     * The available menu options include:
     * 1. Adding a new budget by invoking the setBudget method.
     * 2. Viewing existing budgets by invoking the displayBudgets method.
     * 3. Removing a budget by invoking the removeBudget method.
     * 4. Returning to the main menu, which exits the loop.
     *
     * User input is handled via the Scanner class, and any invalid input prompts an
     * error message, requesting a valid selection.
     */

    public static void budgetMenu() {
        Scanner scanner = new Scanner(System.in);
        String option;

        while (true) {
            System.out.println();
            System.out.println("========== Budgeting & Analysis ==========");
            System.out.println("1. Add Budget");
            System.out.println("2. View Budgets");
            System.out.println("3. Remove Budget");
            System.out.println("4. Allocate more money to a budget");
            System.out.println("5. Back to Main Menu");
            System.out.print("Please select an option: ");
            option = scanner.nextLine();

            switch (option) {
                case "1":
                    setBudget();
                    break;
                case "2":
                    displayBudgets();
                    break;
                case "3":
                    removeBudget();
                    break;
                case "4":
                    allocateToBudget();
                    break;
                case "5":
                    return;
                default:
                    System.out.println("Invalid option. Enter a number between 1 and 5.");
            }
        }
    }

    /**
     * Removes a budget from the current user's budget list based on the provided Budget ID.
     *
     * This method first displays all budgets for the current user. It then prompts the user to
     * input the Budget ID of the budget they wish to remove. The method validates the input to
     * ensure it is not empty and attempts to find and remove a budget with the matching ID.
     *
     * If the Budget ID is not found in the list or an invalid format is provided, appropriate
     * error messages are displayed. Successfully removing a budget will result in a confirmation
     * message.
     *
     * Note: This method directly modifies the budget list of the current user.
     *
     * Implementation Details:
     * - Displays the list of budgets for the user through `displayBudgets()`.
     * - Takes user input for a Budget ID and ensures it is valid.
     * - Iterates through the user's list of budgets and removes the one with the matching ID.
     * - Handles invalid input and non-existent IDs with error handling and feedback.
     */

    public static void allocateToBudget() {
        displayBudgets();
        Scanner scanner = new Scanner(System.in);
        String ID = "";
        while (true) {
            System.out.print("Enter Budget ID: ");
            ID = scanner.nextLine().trim();
            if (!ID.isEmpty()) break;
            System.out.println("ID cannot be empty.");
        }
        List<Budget> budgets=FinTrack.currentUser.getBudgetList();
        for(Budget b:budgets){
                if (b.getBudgetID().equals(ID)) {
                    System.out.println("Enter amount to allocate to budget:");
                    try {
                        double amount = Double.parseDouble(scanner.nextLine().trim());
                        if (amount > FinTrack.currentUser.getBalance()) {
                            System.out.println("Insufficient funds.");
                        }
                        else{
                            b.allocateAmount(amount);
                            System.out.println("Amount allocated to budget.");
                            return;
                        }
                    }
                    catch (NumberFormatException e) {
                        System.out.println("Invalid number format.");
                        return;
                    }
                }
        }
    }
    public static void removeBudget() {
        displayBudgets();
        Scanner scanner = new Scanner(System.in);
        String ID = "";
        while (true) {
            System.out.print("Enter Budget ID: ");
            ID = scanner.nextLine().trim();
            if (!ID.isEmpty()) break;
            System.out.println("ID cannot be empty.");
        }
        List<Budget> budgets = FinTrack.currentUser.getBudgetList();
        for(Budget b:budgets){
            try{
             if(b.getBudgetID().equals(ID)){
                 budgets.remove(b);
                 System.out.println("Budget removed.");
                 return;
               }
            }catch(NumberFormatException e){
                System.out.println("Invalid number format.");
            }
        }
        System.out.println("Budget not found.");
    }

    /**
     * Prompts the user to set a budget for a specific expense category.
     *
     * The method allows the user to select an existing expense category,
     * define a budget amount, and specify a start date and end date for the budget.
     * It performs multiple validations, such as ensuring the category exists,
     * checking sufficient funds, and verifying that the dates are valid.
     * If a budget already exists for the chosen category, the user is prompted
     * to confirm overwriting it.
     *
     * Functionality Includes:
     * 1. Validating the selected category against an existing expense list.
     * 2. Prompting for budget amount and ensuring it does not exceed the user's balance
     *    or fall below zero.
     * 3. Capturing and validating start and end dates for the budget.
     * 4. Allowing the user to overwrite an existing budget for the selected category.
     * 5. Creating and saving the new budget once all validations pass.
     * 6. Displaying the saved budget details upon successful creation.
     *
     * User inputs are handled interactively, and invalid inputs result
     * in appropriate error messages and re-prompts.
     *
     * This method interacts with the `Expense` list and `Budget` list
     * of the current user to ensure proper categorization and budget tracking.
     */

    private static void setBudget() {
        displayExpenses();
        Scanner scanner = new Scanner(System.in);
        double amount;
        String category;
        List<Expense> expenses=FinTrack.currentUser.getExpenseList();
        boolean expenseExist=false;
        Expense expense=null;

        System.out.print("Enter budget category from Expenses list: ");
        category = scanner.nextLine();
        for(Expense e:expenses){
            if(e.getTitle().equals(category)){
                expenseExist=true;
                expense=e;
                break;
            }
        }
        if(!expenseExist){
            System.out.println("Category does not exist in Expenses. Please enter a valid category.");
            return;
        }

        List<Budget> budgets=FinTrack.currentUser.getBudgetList();
        for (Budget b : budgets) {
            if (b.getCategory().equals(category)) {
                System.out.println("Budget is already set for this category. Do you want to overwrite it? (y/n): ");
                while (true) {
                    String choice = scanner.nextLine();
                    if (choice.equals("n")) {
                        return;
                    } else if (choice.equals("y")) {
                        break;
                    } else {
                        System.out.println("Invalid input. Please enter y or n.");
                    }
                }
                break;
            }
        }



        System.out.print("Enter budget amount: ");
        while (true) {
            try {
                amount = Double.parseDouble(scanner.nextLine());
                if(FinTrack.currentUser.getBalance()<0){
                    System.out.println("Insufficient funds. Your Balance is: "+FinTrack.currentUser.getBalance());
                    return;
                }
                if (amount <= 0 || amount > FinTrack.currentUser.getBalance()) {
                    System.out.println("Amount should be greater than zero and less than or equal to your balance. Try again.");
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid amount. Please enter a valid number.");
            }
        }

        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        dateFormat.setLenient(false); // strict parsing
        Date startDate = null;
        Date endDate = null;
        while (startDate == null) {
            System.out.print("Enter start date (yyyy-MM-dd): ");
            String startDateStr = scanner.nextLine().trim();
            try {
                Date parsedDate = dateFormat.parse(startDateStr);
                if (parsedDate.after(new Date())) {
                    startDate = parsedDate;
                } else {
                    System.out.println("Start date must be in the future.");
                }
            } catch (Exception e) {
                System.out.println("Invalid date format. Please use yyyy-MM-dd.");
            }
        }


        while (endDate == null || endDate.before(startDate)) {
            System.out.print("Enter end date (yyyy-MM-dd): ");
            String endDateStr = scanner.nextLine();
            try {
                endDate = dateFormat.parse(endDateStr);
                if (endDate.before(startDate)) {
                    System.out.println("End date cannot be before start date. Try again.");
                }
            } catch (Exception e) {
                System.out.println("Invalid date format. Please use yyyy-MM-dd.");
            }
        }

        Budget newBudget = new Budget(category,amount, startDate, endDate);
        newBudget.extractAmount(expense.getAmount());
        FinTrack.currentUser.addBudget(newBudget);
        System.out.println("Budget saved successfully!");
        System.out.println("----------------------------------");
        newBudget.display();
        System.out.println("----------------------------------");
    }

    /**
     * Displays the list of budgets for the current user.
     *
     * This method checks if the current user's budget list is empty. If it is empty,
     * it prints a message indicating that no budgets have been set. If budgets are
     * present, it iterates through the budget list, displays the details of each
     * budget using their display method, and prints a separator line after each budget.
     */

    public static void displayBudgets() {
        if (FinTrack.currentUser.getBudgetList().isEmpty()) {
            System.out.println("No budgets set.");
        } else {
            System.out.println();
            System.out.println("========== Budget List ==========");
            for (Budget budget : FinTrack.currentUser.getBudgetList()) {
                budget.display();
                System.out.println("----------------------------------");
            }
        }
    }

    /**
     * Authenticates a user by prompting for their email/username and password.
     * Validates the provided credentials against the database.
     *
     * @return a UserAccount object if the provided credentials are valid,
     *         or null if the authentication fails.
     */

    public static UserAccount login(){
        Scanner in = new Scanner (System.in);
        System.out.print("Enter your email or userName: ");
        String input = in.nextLine();
        System.out.print("Enter the password: ");
        String password = in.nextLine();
        return db.checkCredentials(input, password);
    }

    /**
     * Prompts the user to input their username, password, and a valid Gmail address, then constructs
     * and returns a UserAccount object containing the provided data.
     *
     * @return a UserAccount object containing the username, password, and Gmail address provided by the user.
     */

    private static UserAccount getUserData() {
        Scanner in = new Scanner(System.in);
        System.out.print("User name : ");
        String username = in.nextLine();

        System.out.print("Password : ");
        String password = in.nextLine();

        String email;
        while (true) {
            System.out.print("Email (@gmail.com only): ");
            email = in.nextLine();
            if (isValidGmail(email)) {
                break;
            } else {
                System.out.println("Invalid email format. Please enter a valid @gmail.com email.");
            }
        }

        return new UserAccount(username, password, email);
    }

    /**
     * Checks if the given email is a valid Gmail address.
     *
     * @param email the email address to validate
     * @return true if the email is a valid Gmail address, false otherwise
     */
    private static boolean isValidGmail(String email) {
        return email.matches("^[A-Za-z0-9+_.-]+@gmail\\.com$");
    }

    /**
     * Handles the user sign-up process by validating user information and saving
     * their account data if it does not already exist in the database.
     *
     * @return {@code true} if the user account was successfully created,
     *         {@code false} if the email or username already exists in the database.
     */


    public static boolean signUp(){
        UserAccount newUser =getUserData();
        String email = newUser.getEmail();
        String username=newUser.getUserName();
        if (db.userExists(email,username)){
            System.out.println("Email already exists ,Try to login");
            return false ;
        }
        else {
            db.saveUser(newUser);
            System.out.println("The user account is created");
            FinTrack.currentUser = newUser;
            return true;
        }

    }
}