public class Main {

    public static final String USERS_FILE = "users.txt";
    public static final String POSTS_FILE = "posts.txt";
    public static final String COMMENTS_FILE = "comments.txt";
    public static final String MESSAGES_FILE = "messages.txt";
    public static final String NOTIFICATIONS_FILE = "notifications.txt";


    public static User loggedInUser = null;

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("   SOCIAL MEDIA SYSTEM STARTING   ");
        System.out.println("==================================");

        try {

            System.out.println("Loading users...");
            FileManager.loadUsers(USERS_FILE);

            System.out.println("Loading posts...");
            FileManager.loadPosts(POSTS_FILE);

            System.out.println("Loading comments...");
            FileManager.loadComments(COMMENTS_FILE);

            System.out.println("Loading messages...");
            FileManager.loadMessages(MESSAGES_FILE);

            System.out.println("Loading notifications...");
            FileManager.loadNotifications(NOTIFICATIONS_FILE);

            System.out.println("All data loaded successfully!\n");

        } catch (Exception e) {
            System.out.println("Error while loading files: " + e.getMessage());
        }

        UserSystem.showStartScreen();

        System.out.println("\n==================================");
        System.out.println("      SYSTEM CLOSED SAFELY       ");
        System.out.println("==================================");
    }
}