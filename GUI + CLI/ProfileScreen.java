import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;

import java.util.ArrayList;

public class ProfileScreen {

    public static Scene getScene(String username) {

        User targetUser = null;

        for (User u : DataStore.users) {
            if (u.name.equalsIgnoreCase(username)) {
                targetUser = u;
                break;
            }
        }

        if (targetUser == null) {

            VBox errorBox = new VBox(10);
            errorBox.setAlignment(Pos.CENTER);

            Label msg = new Label("User not found!");

            Button back = new Button("Back");
            back.setOnAction(e ->
                    AppMain.window.setScene(DashboardScreen.getScene())
            );

            errorBox.getChildren().addAll(msg, back);
            return new Scene(errorBox, 400, 300);
        }


        final User user = targetUser;

        VBox layout = new VBox(12);
        layout.setPadding(new Insets(15));
        layout.setAlignment(Pos.TOP_CENTER);


        Label title = new Label("Profile");

        Label name = new Label("Name: " + user.name);
        Label bio = new Label("Bio: " + user.bio);

        int followers = 0;
        for (User u : DataStore.users) {
            if (u.isFollowing(user.name)) {
                followers++;
            }
        }

        Label followersLbl = new Label("Followers: " + followers);
        Label followingLbl = new Label("Following: " + user.following.size());

        int postsCount = 0;
        ArrayList<Post> recentPosts = new ArrayList<>();

        for (Post p : DataStore.posts) {
            if (p.username.equalsIgnoreCase(user.name)) {
                postsCount++;
                recentPosts.add(p);
            }
        }

        Label postsLbl = new Label("Posts: " + postsCount);


        Button followBtn = new Button();

        boolean isFollowing = Main.loggedInUser.isFollowing(user.name);

        if (user.name.equalsIgnoreCase(Main.loggedInUser.name)) {
            followBtn.setText("This is you");
            followBtn.setDisable(true);
        } else if (isFollowing) {
            followBtn.setText("Unfollow");
        } else {
            followBtn.setText("Follow");
        }

        followBtn.setOnAction(e -> {

            if (user.name.equalsIgnoreCase(Main.loggedInUser.name)) {
                return;
            }

            if (Main.loggedInUser.isFollowing(user.name)) {
                Main.loggedInUser.following.remove(user.name);
                followBtn.setText("Follow");
            } else {
                Main.loggedInUser.follow(user.name);
                followBtn.setText("Unfollow");
            }

            FileManager.saveUsers(Main.USERS_FILE);

            AppMain.window.setScene(getScene(username));
        });


        Label recentTitle = new Label("Recent Posts:");

        VBox postsBox = new VBox(5);

        int start = Math.max(0, recentPosts.size() - 3);

        for (int i = start; i < recentPosts.size(); i++) {
            Post p = recentPosts.get(i);

            Label postLabel = new Label("• " + p.content + " (" + p.likes + " likes)");
            postsBox.getChildren().add(postLabel);
        }

        if (recentPosts.isEmpty()) {
            postsBox.getChildren().add(new Label("No posts yet."));
        }

        TextField searchField = new TextField();
        searchField.setPromptText("Search user...");

        Button searchBtn = new Button("View Profile");

        searchBtn.setOnAction(e -> {
            String searchName = searchField.getText().trim();
            if (!searchName.isEmpty()) {
                AppMain.window.setScene(ProfileScreen.getScene(searchName));
            }
        });

        HBox searchBox = new HBox(10);
        searchBox.setAlignment(Pos.CENTER);
        searchBox.getChildren().addAll(searchField, searchBtn);

        Button backBtn = new Button("Back to Dashboard");

        backBtn.setOnAction(e ->
                AppMain.window.setScene(DashboardScreen.getScene())
        );

        layout.getChildren().addAll(
                title,
                name,
                bio,
                followersLbl,
                followingLbl,
                postsLbl,
                followBtn,
                new Label(""),
                recentTitle,
                postsBox,
                new Label(""),
                searchBox,
                backBtn
        );

        return new Scene(layout, 500, 600);
    }
}