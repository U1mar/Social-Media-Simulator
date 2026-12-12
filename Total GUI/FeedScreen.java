import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;
import java.util.Date;
import java.text.SimpleDateFormat;

public class FeedScreen {

    static SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy, hh:mm a");

    public static Scene getScene() {

        VBox feed = new VBox(15);
        feed.setPadding(new Insets(15));

        Label title = new Label("YOUR FEED");
        feed.getChildren().add(title);

        for (int i = DataStore.posts.size() - 1; i >= 0; i--) {

            Post p = DataStore.posts.get(i);

            if (!Main.loggedInUser.isFollowing(p.username)
                    && !p.username.equals(Main.loggedInUser.name)) continue;

            VBox card = new VBox(10);
            card.setPadding(new Insets(10));

            Label user = new Label("👤 " + p.username);
            Label content = new Label(p.content);
            content.setWrapText(true);

            int commentCount = 0;
            for (String[] c : DataStore.comments) {
                if (Integer.parseInt(c[0]) == p.postId) commentCount++;
            }

            Label stats = new Label("👍 " + p.likes + " | 💬 " + commentCount);
            Label time = new Label("🕒 " + sdf.format(new Date(p.timestamp)));

            Button likeBtn = new Button("👍 Like");
            Button commentBtn = new Button("💬 Comment");
            Button viewBtn = new Button("👁 View Comments");
            Button deleteBtn = new Button("🗑 Delete");

            if (!p.username.equals(Main.loggedInUser.name)) {
                deleteBtn.setDisable(true);
            }

            HBox actions = new HBox(10);
            actions.getChildren().addAll(likeBtn, commentBtn, viewBtn, deleteBtn);

            likeBtn.setOnAction(e -> {
                likeBtn.setDisable(true);
                PostSystem.likePostById(p.postId);
                AppMain.window.setScene(getScene());
            });

            commentBtn.setOnAction(e -> {
                TextInputDialog d = new TextInputDialog();
                d.setHeaderText("Add Comment");

                d.showAndWait().ifPresent(t -> {
                    PostSystem.addComment(p.postId, t);
                    AppMain.window.setScene(getScene());
                });
            });

            viewBtn.setOnAction(e -> showComments(p.postId));

            deleteBtn.setOnAction(e -> {
                DataStore.posts.remove(p);
                FileManager.savePosts(Main.POSTS_FILE);
                AppMain.window.setScene(getScene());
            });

            card.getChildren().addAll(user, content, stats, time, actions);
            feed.getChildren().add(card);
        }

        Button back = new Button("⬅ Back");
        back.setOnAction(e -> AppMain.window.setScene(DashboardScreen.getScene()));

        feed.getChildren().add(back);

        ScrollPane sp = new ScrollPane(feed);
        sp.setFitToWidth(true);

        return new Scene(sp, 480, 600);
    }

    private static void showComments(int postId) {

        StringBuilder sb = new StringBuilder();

        for (String[] c : DataStore.comments) {
            if (Integer.parseInt(c[0]) == postId) {
                sb.append("👤 ").append(c[1])
                        .append(": ")
                        .append(c[2])
                        .append("\n");
            }
        }

        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle("Comments");
        a.setHeaderText("Post Comments");
        a.setContentText(sb.length() == 0 ? "No comments yet." : sb.toString());

        a.showAndWait();
    }
}