import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;

public class NotificationScreen {

    public static Scene getScene() {

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(15));
        layout.setAlignment(Pos.TOP_CENTER);

        Label title = new Label("Notifications");

        VBox listBox = new VBox(8);
        boolean hasAny = false;

        for (Notification n : DataStore.notifications) {
            if (n.username.equals(Main.loggedInUser.name)) {
                n.isRead = true;
            }
        }

        FileManager.saveNotifications(Main.NOTIFICATIONS_FILE);

        for (Notification n : DataStore.notifications) {

            if (n.username.equals(Main.loggedInUser.name)) {

                hasAny = true;

                String text = n.message;

                if (!n.isRead) {
                    text = "NEW: " + text;
                }

                Label item = new Label("• " + n.type + " : " + text);
                listBox.getChildren().add(item);
            }
        }

        if (!hasAny) {
            listBox.getChildren().add(new Label("No notifications yet."));
        }

        Button backBtn = new Button("Back");
        backBtn.setOnAction(e -> AppMain.window.setScene(DashboardScreen.getScene()));

        layout.getChildren().addAll(title, listBox, backBtn);

        return new Scene(layout, 450, 500);
    }
}