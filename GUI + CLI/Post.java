public class Post extends Activity implements Displayable {

    public int postId;
    public String content;
    public int likes;

    public Post(int postId, String username, String content, int likes, long timestamp) {
        super(username, timestamp);
        this.postId = postId;
        this.content = content;
        this.likes = likes;
    }

    @Override
    public void display() {
        System.out.println("----------------------------------");
        System.out.println("Post ID : " + postId);
        System.out.println("User    : " + username);
        System.out.println("Content : " + content);
        System.out.println("Likes   : " + likes);
        System.out.println("----------------------------------");
    }
}