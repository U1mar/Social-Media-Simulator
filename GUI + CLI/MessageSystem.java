import java.util.*;

public class MessageSystem {

    public static void sendMessage() {

        List<String> followingList = Main.loggedInUser.following;

        if (followingList.isEmpty()) {
            System.out.println("You are not following anyone.");
            return;
        }

        System.out.println("\n===== SELECT USER TO MESSAGE =====");

        for (int i = 0; i < followingList.size(); i++) {
            System.out.println((i + 1) + ". " + followingList.get(i));
        }

        System.out.print("Enter choice: ");
        int choice = UserSystem.input.nextInt();
        UserSystem.input.nextLine();

        if (choice < 1 || choice > followingList.size()) {
            System.out.println("Invalid selection.");
            return;
        }

        String receiver = followingList.get(choice - 1);

        if (receiver.equalsIgnoreCase(Main.loggedInUser.name)) {
            System.out.println("Cannot message yourself.");
            return;
        }

        System.out.print("Enter message: ");
        String text = UserSystem.input.nextLine();

        long timestamp = System.currentTimeMillis() / 1000;

        Message m = new Message(
                Main.loggedInUser.name,
                receiver,
                text,
                timestamp
        );

        DataStore.messages.add(m);
        FileManager.saveMessages(Main.MESSAGES_FILE);

        Notification n = new Notification(
                receiver,
                "MESSAGE",
                Main.loggedInUser.name + " sent you a message",
                timestamp
        );

        DataStore.notifications.add(n);
        FileManager.saveNotifications(Main.NOTIFICATIONS_FILE);

        System.out.println("Message sent!");
    }

    public static void viewChats() {

        List<String> followingList = Main.loggedInUser.following;

        if (followingList.isEmpty()) {
            System.out.println("You are not following anyone.");
            return;
        }

        System.out.println("\n===== USERS YOU CAN CHAT WITH =====");

        for (int i = 0; i < followingList.size(); i++) {
            System.out.println((i + 1) + ". " + followingList.get(i));
        }

        System.out.print("Select user number to open chat: ");
        int choice = UserSystem.input.nextInt();
        UserSystem.input.nextLine();

        if (choice < 1 || choice > followingList.size()) {
            System.out.println("Invalid selection.");
            return;
        }

        String otherUser = followingList.get(choice - 1);
        String currentUser = Main.loggedInUser.name;

        System.out.println("\n===== CHAT WITH " + otherUser + " =====");

        boolean found = false;

        for (Message m : DataStore.messages) {

            boolean condition =
                    (m.sender.equalsIgnoreCase(currentUser) && m.receiver.equalsIgnoreCase(otherUser)) ||
                    (m.sender.equalsIgnoreCase(otherUser) && m.receiver.equalsIgnoreCase(currentUser));

            if (condition) {
                System.out.println(m.sender + " -> " + m.receiver + ": " + m.text);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No chat history found.");
        }
    }


    public static void viewNotifications() {

        System.out.println("\n===== YOUR NOTIFICATIONS =====");

        boolean found = false;

        for (Notification n : DataStore.notifications) {

            if (n.username.equalsIgnoreCase(Main.loggedInUser.name)) {
                System.out.println(n.type + " - " + n.message);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No notifications.");
        }
    }
}