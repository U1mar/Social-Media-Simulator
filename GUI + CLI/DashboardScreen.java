import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;

public class DashboardScreen {

    public static Scene getScene() {

        VBox layout = new VBox(15);
        layout.setAlignment(Pos.TOP_CENTER);
        layout.setPadding(new Insets(20));


        Label title = new Label("👋 Welcome, " + Main.loggedInUser.name);
        Label subtitle = new Label("🚀 Choose what you want to do");


        Label social = new Label("📰 Social Feed");

        Button feedBtn = new Button("📱 View Feed");
        Button postBtn = new Button("✍ Create Post");

        VBox socialBox = new VBox(8, social, feedBtn, postBtn);

        Label connect = new Label("👥 Connections");

        Button followBtn = new Button("➕ Follow User");
        Button unfollowBtn = new Button("➖ Unfollow User");

        VBox connectBox = new VBox(8, connect, followBtn, unfollowBtn);

        Label chat = new Label("💬 Messages");

        Button msgBtn = new Button("📨 Open Chats");

        VBox chatBox = new VBox(8, chat, msgBtn);

        Label system = new Label("🔔 Notifications");

        int unread = 0;
        for (Notification n : DataStore.notifications) {
            if (n.username.equals(Main.loggedInUser.name) && !n.isRead) {
                unread++;
            }
        }

        Button notifBtn;
        if (unread > 0) {
            notifBtn = new Button("🕭 Notifications (" + unread + ")");
        } else {
            notifBtn = new Button("🕭 Notifications");
        }

        VBox systemBox = new VBox(8, system, notifBtn);

        Button logoutBtn = new Button("🚪 Logout");

        logoutBtn.setOnAction(e -> {
            Main.loggedInUser = null;
            AppMain.window.setScene(LoginScreen.getScene());
        });

        feedBtn.setOnAction(e -> AppMain.window.setScene(FeedScreen.getScene()));
        postBtn.setOnAction(e -> AppMain.window.setScene(CreatePostScreen.getScene()));

        followBtn.setOnAction(e -> UserSystem.followUserGUI());
        unfollowBtn.setOnAction(e -> UserSystem.unfollowUserGUI());

        msgBtn.setOnAction(e -> AppMain.window.setScene(MessageScreen.getScene()));
        notifBtn.setOnAction(e -> AppMain.window.setScene(NotificationScreen.getScene()));

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);


        layout.getChildren().addAll(
                title,
                subtitle,

                new Separator(),

                socialBox,
                new Separator(),

                connectBox,
                new Separator(),

                chatBox,
                new Separator(),

                systemBox,

                spacer,
                logoutBtn
        );

        return new Scene(layout, 500, 620);
    }
}