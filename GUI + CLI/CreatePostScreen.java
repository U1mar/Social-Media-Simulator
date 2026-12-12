import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;

public class CreatePostScreen {

    public static Scene getScene() {

        VBox layout = new VBox(15);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.CENTER);

        Label title = new Label("Create New Post");

        TextArea postArea = new TextArea();
        postArea.setPromptText("What's on your mind?");
        postArea.setWrapText(true);
        postArea.setPrefHeight(150);
        postArea.setPrefWidth(300);

        Button postBtn = new Button("Post");
        Button backBtn = new Button("Back");

        HBox btnRow = new HBox(10);
        btnRow.setAlignment(Pos.CENTER);
        btnRow.getChildren().addAll(postBtn, backBtn);

        Label message = new Label("");

        postBtn.setOnAction(e -> {

            String content = postArea.getText().trim();

            if (content.isEmpty()) {
                message.setText("Post cannot be empty!");
                return;
            }

            int postId = DataStore.posts.isEmpty() ? 1 : DataStore.posts.get(DataStore.posts.size() - 1).postId + 1;

            Post newPost = new Post(
                    postId,
                    Main.loggedInUser.name,
                    content,
                    0,
                    System.currentTimeMillis());

            DataStore.posts.add(newPost);
            FileManager.savePosts(Main.POSTS_FILE);

            message.setText("Post created successfully!");

            AppMain.window.setScene(FeedScreen.getScene());
        });


        backBtn.setOnAction(e -> {
            AppMain.window.setScene(DashboardScreen.getScene());
        });


        layout.getChildren().addAll(
                title,
                postArea,
                btnRow,
                message);

        return new Scene(layout, 450, 350);
    }
}