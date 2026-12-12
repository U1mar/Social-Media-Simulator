import javafx.application.Application;
import javafx.stage.Stage;

public class AppMain extends Application {

    public static Stage window;

    @Override
    public void start(Stage primaryStage) {

        window = primaryStage;

        FileManager.loadUsers(Main.USERS_FILE);
        FileManager.loadPosts(Main.POSTS_FILE);
        FileManager.loadComments(Main.COMMENTS_FILE);
        FileManager.loadMessages(Main.MESSAGES_FILE);
        FileManager.loadNotifications(Main.NOTIFICATIONS_FILE);

        window.setScene(LoginScreen.getScene());

        window.setTitle("Social Media System");


        window.setWidth(900);
        window.setHeight(650);

        window.setResizable(true);

        window.show();

        System.out.println("App started successfully.");
    }

    public static void main(String[] args) {
        launch(args);
    }
}