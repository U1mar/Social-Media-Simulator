import java.util.*;
import javafx.scene.control.TextInputDialog;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

public class UserSystem {

    public static Scanner input = new Scanner(System.in);

    public static void showStartScreen() {
        while (true) {
            System.out.println("\n--- Welcome to Social Media App ---");
            System.out.println("1. Sign Up");
            System.out.println("2. Log In");
            System.out.println("3. Exit");

            System.out.print("Choose: ");

            int choice = input.nextInt();
            input.nextLine();

            if (choice == 1) signUp();
            else if (choice == 2) login();
            else {
                System.out.println("Goodbye!");
                break;
            }
        }
    }

    public static void signUp() {
        System.out.println("\n--- Sign Up ---");

        System.out.print("Enter username: ");
        String name = input.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Username cannot be empty.");
            return;
        }

        for (User u : DataStore.users) {
            if (u.name.equalsIgnoreCase(name)) {
                System.out.println("Username already taken.");
                return;
            }
        }

        System.out.print("Enter password: ");
        String id = input.nextLine().trim();

        System.out.print("Enter bio: ");
        String bio = input.nextLine();

        User newUser = new User(name, id, bio);
        DataStore.users.add(newUser);
        FileManager.saveUsers(Main.USERS_FILE);

        System.out.println("Signup successful! Please log in.");
    }


    public static void login() {
        System.out.println("\n--- Login ---");

        System.out.print("Enter username: ");
        String name = input.nextLine();

        System.out.print("Enter password: ");
        String id = input.nextLine();

        for (User u : DataStore.users) {
            if (u.name.equalsIgnoreCase(name) && u.id.equals(id)) {
                Main.loggedInUser = u;
                showMainMenu();
                return;
            }
        }

        System.out.println("Invalid credentials.");
    }

        public static void followUserGUI() {

        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Follow User");
        dialog.setHeaderText("Enter username to view profile");
        dialog.setContentText("Username:");

        dialog.showAndWait().ifPresent(name -> {

            if (name.equalsIgnoreCase(Main.loggedInUser.name)) {
                showAlert("You cannot follow yourself.");
                return;
            }

            User foundUser = null;

            for (User u : DataStore.users) {
                if (u.name.equalsIgnoreCase(name)) {
                    foundUser = u;
                    break;
                }
            }

            if (foundUser == null) {
                showAlert("User not found.");
                return;
            }

            final User targetUser = foundUser;

            Alert preview = new Alert(Alert.AlertType.CONFIRMATION);
            preview.setTitle("User Profile");
            preview.setHeaderText(targetUser.name);
            preview.setContentText(
                    "Bio: " + targetUser.bio +
                    "\n\nDo you want to follow this user?"
            );

            ButtonType followBtn = new ButtonType("Follow");
            ButtonType cancelBtn = new ButtonType("Cancel");

            preview.getButtonTypes().setAll(followBtn, cancelBtn);

            preview.showAndWait().ifPresent(response -> {

                if (response == followBtn) {

                    if (Main.loggedInUser.isFollowing(targetUser.name)) {
                        showAlert("Already following.");
                        return;
                    }

                    Main.loggedInUser.follow(targetUser.name);

                    DataStore.notifications.add(
                            new Notification(
                                    targetUser.name,
                                    "FOLLOW",
                                    Main.loggedInUser.name + " followed you",
                                    System.currentTimeMillis()
                            )
                    );

                    FileManager.saveUsers(Main.USERS_FILE);
                    FileManager.saveNotifications(Main.NOTIFICATIONS_FILE);

                    showAlert("Now following " + targetUser.name);
                }
            });
        });
    }


    public static void unfollowUserGUI() {

        if (Main.loggedInUser.following.isEmpty()) {
            showAlert("You are not following anyone.");
            return;
        }

        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Unfollow User");
        dialog.setHeaderText("Enter username to unfollow");
        dialog.setContentText("Username:");

        dialog.showAndWait().ifPresent(name -> {

            if (!Main.loggedInUser.isFollowing(name)) {
                showAlert("You are not following this user.");
                return;
            }

            Main.loggedInUser.following.remove(name);
            FileManager.saveUsers(Main.USERS_FILE);

            showAlert("Unfollowed " + name);
        });
    }


    private static void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(msg);
        alert.showAndWait();
    }


    public static void showMainMenu() {
        while (Main.loggedInUser != null) {

            System.out.println("\n-----------------------------");
            System.out.println("Welcome, " + Main.loggedInUser.name + "!");
            System.out.println("-----------------------------");

            System.out.println("1. View Feed");
            System.out.println("2. Create Post");
            System.out.println("3. Follow User");
            System.out.println("4. Message User");
            System.out.println("5. View Chats");
            System.out.println("6. Notifications");
            System.out.println("7. View My Profile");
            System.out.println("8. Update Bio");
            System.out.println("9. View Other Profile");
            System.out.println("10. Logout");

            System.out.print("Choose: ");

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1: PostSystem.viewFeed(); break;
                case 2: PostSystem.createPost(); break;
                case 3: followUserGUI(); break;
                case 4: MessageSystem.sendMessage(); break;
                case 5: MessageSystem.viewChats(); break;
                case 6: MessageSystem.viewNotifications(); break;
                case 7: viewMyProfile(); break;
                case 8: updateBio(); break;
                case 9: viewOtherProfile(); break;
                case 10: logout(); break;
                default: System.out.println("Invalid choice.");
            }
        }
    }


    public static void followUser() {}
    public static void unfollowUser() {}
    public static void viewMyProfile() {}
    public static void updateBio() {}
    public static void viewOtherProfile() {}
    public static void logout() {}
}