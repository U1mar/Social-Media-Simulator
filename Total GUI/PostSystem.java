public class PostSystem {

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
}