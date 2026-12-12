import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;

public class SignUpScreen {

    public static Scene getScene() {

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(15));
        layout.setAlignment(Pos.CENTER);

        Label title = new Label("Create New Account");

        TextField username = new TextField();
        username.setPromptText("Username");

        PasswordField password = new PasswordField();
        password.setPromptText("Password");

        TextField bio = new TextField();
        bio.setPromptText("Bio");

        Label message = new Label("");

        Button signUpBtn = new Button("Sign Up");
        Button backBtn = new Button("Back to Login");

        signUpBtn.setOnAction(e -> {

            String name = username.getText().trim();
            String pass = password.getText().trim();
            String userBio = bio.getText().trim();

            if (name.isEmpty() || pass.isEmpty()) {
                message.setText("Username and password required!");
                return;
            }

            
            for (User u : DataStore.users) {
                if (u.name.equalsIgnoreCase(name)) {
                    message.setText("Username already exists!");
                    return;
                }
            }

            User newUser = new User(name, pass, userBio);

            DataStore.users.add(newUser);
            FileManager.saveUsers(Main.USERS_FILE);

            message.setText("Account created successfully!");

            AppMain.window.setScene(LoginScreen.getScene());
        });


        backBtn.setOnAction(e ->
                AppMain.window.setScene(LoginScreen.getScene())
        );

        layout.getChildren().addAll(
                title,
                username,
                password,
                bio,
                signUpBtn,
                backBtn,
                message
        );

        return new Scene(layout, 400, 350);
    }
}