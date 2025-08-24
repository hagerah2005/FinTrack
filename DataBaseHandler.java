import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles user data persistence and authentication by serializing and deserializing user accounts.
 * Provides methods to load, save, update, and remove user accounts, as well as verify login credentials.
 */
public class DataBaseHandler {
    private static String fileName = "users.ser";
    private List<UserAccount> usersList = new ArrayList<>();

    /**
     * Constructs a DataBaseHandler and loads existing users from the file.
     * Prints summary information for each loaded user.
     */
    public DataBaseHandler() {
        usersList = loadUsers();
    }

    /**
     * Loads the list of users from the serialized file.
     *
     * @return a list of deserialized UserAccount objects
     */
    public List<UserAccount> loadUsers() {
        List<UserAccount> users = new ArrayList<>();
        File file = new File(fileName);
        if (!file.exists()) {
            return users;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            users = (List<UserAccount>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error reading users: " + e.getMessage());
        }
        return users;
    }

    /**
     * Saves a new user to the user list and persists it to the file.
     *
     * @param newUser the user to be added
     */
    public void saveUser(UserAccount newUser) {
        usersList.add(newUser);
        writeUsersToFile();
    }

    /**
     * Checks if a user with the specified email or username already exists.
     *
     * @param email    the email to check
     * @param userName the username to check
     * @return true if a matching user exists, false otherwise
     */
    public boolean userExists(String email, String userName) {
        for (UserAccount user : usersList) {
            if (user.getEmail().equalsIgnoreCase(email) || user.getUserName().equalsIgnoreCase(userName)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Checks the credentials provided for login.
     * Supports login by email or username and sets the logged-in user in FinTrack.
     *
     * @param input    the username or email
     * @param password the password
     * @return the matching UserAccount if credentials are valid; null otherwise
     */
    public UserAccount checkCredentials(String input, String password) {
        for (UserAccount user : usersList) {
            if (input.contains("@") && input.contains(".com")) {
                if (user.getEmail().equals(input) && user.getPassword().equals(password)) {
                    System.out.println("Login successful! Welcome, " + user.getUserName());
                    FinTrack.currentUser = user;
                    return user;
                }
            } else {
                if (user.getUserName().equals(input) && user.getPassword().equals(password)) {
                    System.out.println("Login successful! Welcome, " + user.getUserName());
                    FinTrack.currentUser = user;
                    return user;
                }
            }
        }
        System.out.println("Login failed. Invalid email or password.");
        return null;
    }

    /**
     * Updates the current user's information in the file before exiting the application.
     */
    public void updateUserBeforeExit() {
        if (FinTrack.currentUser == null) return;
        for (int i = 0; i < usersList.size(); i++) {
            UserAccount user = usersList.get(i);
            if (user.getEmail().equals(FinTrack.currentUser.getEmail())) {
                usersList.set(i, FinTrack.currentUser); // Replace with updated user
                break;
            }
        }
        writeUsersToFile();
    }

    /**
     * Returns the list of all user accounts.
     *
     * @return the list of UserAccount objects
     */
    public List<UserAccount> getUsersList() {
        return usersList;
    }

    /**
     * Removes the currently logged-in user from the list and updates the file.
     * Prints a success message if the user is removed.
     */
    public void removeUser() {
        boolean removed = false;
        for (int i = 0; i < usersList.size(); i++) {
            UserAccount user = usersList.get(i);
            if (user.equals(FinTrack.currentUser)) {
                usersList.remove(i);
                removed = true;
                break;
            }
        }
        if (removed) {
            writeUsersToFile(); // Save changes to file
            System.out.println("Account removed successfully.");
        }
    }

    /**
     * Serializes the current list of users to the file.
     */
    private void writeUsersToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(usersList);
        } catch (IOException e) {
            System.out.println("Error saving user list: " + e.getMessage());
        }
    }
}
