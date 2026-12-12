import java.util.Date;
import java.text.SimpleDateFormat;

public class PostSystem {

    static String lastLikedAction = "";
    static SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy, hh:mm a");

    public static void likePostById(int postId) {

    String key = Main.loggedInUser.name + "_" + postId;


    if (DataStore.likedPosts.contains(key)) {
        return;
    }

    for (Post p : DataStore.posts) {

        if (p.postId == postId) {


            DataStore.likedPosts.add(key);

            p.likes++;

            FileManager.savePosts(Main.POSTS_FILE);

            if (!p.username.equals(Main.loggedInUser.name)) {

                DataStore.notifications.add(
                        new Notification(
                                p.username,
                                "LIKE",
                                Main.loggedInUser.name + " liked your post",
                                System.currentTimeMillis()
                        )
                );

                FileManager.saveNotifications(Main.NOTIFICATIONS_FILE);
            }

            return;
        }
    }
}

    public static void addComment(int postId, String commentText) {

        if (commentText.trim().isEmpty()) return;

        DataStore.comments.add(
                new String[]{String.valueOf(postId), Main.loggedInUser.name, commentText}
        );

        FileManager.saveComments(Main.COMMENTS_FILE);
    }

    public static void viewComments(int postId) {

        System.out.println("\n💬 Comments:");

        boolean found = false;

        for (String[] c : DataStore.comments) {
            if (Integer.parseInt(c[0]) == postId) {
                System.out.println("👤 " + c[1] + ": " + c[2]);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No comments yet.");
        }
    }


    public static void viewFeed() {

        if (Main.loggedInUser == null) {
            System.out.println("Please log in first.");
            return;
        }

        System.out.println("\n======= YOUR FEED =======");

        boolean foundAny = false;

        for (int i = DataStore.posts.size() - 1; i >= 0; i--) {

            Post p = DataStore.posts.get(i);

            if (Main.loggedInUser.isFollowing(p.username)
                    || p.username.equals(Main.loggedInUser.name)) {

                foundAny = true;

                int commentCount = 0;
                for (String[] c : DataStore.comments) {
                    if (Integer.parseInt(c[0]) == p.postId) {
                        commentCount++;
                    }
                }

                System.out.println("\n----------------------------------");
                System.out.println("User : " + p.username);
                System.out.println("Post : " + p.content);
                System.out.println("Likes: " + p.likes + " | Comments: " + commentCount);
                System.out.println("Time : " + sdf.format(new Date(p.timestamp)));
                System.out.println("----------------------------------");

                System.out.println("[1] Like  [2] Comment  [3] Skip  [4] Back");
                System.out.print("Choose: ");

                int choice = UserSystem.input.nextInt();
                UserSystem.input.nextLine();

                if (choice == 1) {
                    likePostById(p.postId);
                }

                else if (choice == 2) {
                    System.out.print("Enter comment: ");
                    addComment(p.postId, UserSystem.input.nextLine());
                }

                else if (choice == 4) {
                    return;
                }
            }
        }

        if (!foundAny) {
            System.out.println("No posts found.");
        }
    }

    public static void createPost() {

        System.out.print("Enter post content: ");
        String content = UserSystem.input.nextLine();

        if (content.trim().isEmpty()) {
            System.out.println("Post cannot be empty.");
            return;
        }

        int postId = DataStore.posts.isEmpty() ? 1 : DataStore.posts.get(DataStore.posts.size() - 1).postId + 1;

        Post newPost = new Post(
                postId,
                Main.loggedInUser.name,
                content,
                0,
                System.currentTimeMillis()
        );

        DataStore.posts.add(newPost);
        FileManager.savePosts(Main.POSTS_FILE);

        System.out.println("Post created successfully!");
    }
}