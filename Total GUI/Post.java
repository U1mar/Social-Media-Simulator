public class Post extends Activity {

    public int postId;
    public String content;
    public int likes;

    public Post(int postId, String username, String content, int likes, long timestamp) {
        super(username, timestamp);
        this.postId = postId;
        this.content = content;
        this.likes = likes;
    }
}