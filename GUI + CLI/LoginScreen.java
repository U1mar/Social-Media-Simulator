import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Pos;

public class LoginScreen {

    public static Scene getScene() {

        Label title = new Label("Social Media Login");

        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");

        Label message = new Label("");

        Button loginBtn = new Button("Login");
        Button signUpBtn = new Button("Create Account");

        loginBtn.setOnAction(e -> {

            String username = usernameField.getText();
            String password = passwordField.getText();

            for (User u : DataStore.users) {
                if (u.name.equalsIgnoreCase(username) && u.id.equals(password)) {

                    Main.loggedInUser = u;

                    message.setText("Login successful!");

                    AppMain.window.setScene(DashboardScreen.getScene());
                    return;
                }
            }

            message.setText("Invalid credentials!");
        });

        signUpBtn.setOnAction(e ->
                AppMain.window.setScene(SignUpScreen.getScene())
        );

        VBox layout = new VBox(10);
        layout.setAlignment(Pos.CENTER);

        layout.getChildren().addAll(
                title,
                usernameField,
                passwordField,
                loginBtn,
                signUpBtn,
                message
        );

        return new Scene(layout, 400, 320);
    }
}