import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;
import java.util.ArrayList;
import java.text.SimpleDateFormat;
import java.util.Date;

public class MessageScreen {

    public static Scene getScene() {

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(15));

        Label title = new Label("Messages");
        layout.getChildren().add(title);

        ArrayList<String> chatUsers = new ArrayList<>();

        for (Message m : DataStore.messages) {
            if (m.sender.equals(Main.loggedInUser.name) && !chatUsers.contains(m.receiver)) {
                chatUsers.add(m.receiver);
            }
            if (m.receiver.equals(Main.loggedInUser.name) && !chatUsers.contains(m.sender)) {
                chatUsers.add(m.sender);
            }
        }

        for (String f : Main.loggedInUser.following) {
            if (!chatUsers.contains(f)) {
                chatUsers.add(f);
            }
        }

        for (String user : chatUsers) {
            Button btn = new Button("Chat with " + user);
            btn.setOnAction(e -> openChat(user));
            layout.getChildren().add(btn);
        }

        Button back = new Button("Back");
        back.setOnAction(e -> AppMain.window.setScene(DashboardScreen.getScene()));

        layout.getChildren().add(back);

        return new Scene(layout, 400, 500);
    }

    private static void openChat(String otherUser) {

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(10));

        TextArea chatBox = new TextArea();
        chatBox.setEditable(false);

        StringBuilder sb = new StringBuilder();

        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy, hh:mm a");

        for (Message m : DataStore.messages) {
            if ((m.sender.equals(Main.loggedInUser.name) && m.receiver.equals(otherUser))
                    || (m.sender.equals(otherUser) && m.receiver.equals(Main.loggedInUser.name))) {

                sb.append(m.sender)
                  .append(" [")
                  .append(sdf.format(new Date(m.timestamp)))
                  .append("]")
                  .append(": ")
                  .append(m.text)
                  .append("\n");
            }
        }

        chatBox.setText(sb.toString());

        TextField input = new TextField();
        Button send = new Button("Send");

        send.setOnAction(e -> {
            if (!input.getText().trim().isEmpty()) {
                Message msg = new Message(
                        Main.loggedInUser.name,
                        otherUser,
                        input.getText(),
                        System.currentTimeMillis()
                );
                DataStore.messages.add(msg);
                
                Notification n = new Notification(
                        otherUser,
                        "MESSAGE",
                        Main.loggedInUser.name + " sent you a message",
                        System.currentTimeMillis()
                );
                DataStore.notifications.add(n);
                
                FileManager.saveMessages(Main.MESSAGES_FILE);
                FileManager.saveNotifications(Main.NOTIFICATIONS_FILE);
                AppMain.window.setScene(getScene());
            }
        });

        Button back = new Button("Back");
        back.setOnAction(e -> AppMain.window.setScene(getScene()));

        layout.getChildren().addAll(chatBox, input, send, back);

        AppMain.window.setScene(new Scene(layout, 400, 500));
    }
}