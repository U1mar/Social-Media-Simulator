import javafx.scene.control.TextInputDialog;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

public class UserSystem {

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
}