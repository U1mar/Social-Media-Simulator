import java.util.*;

public class User {
    public String name;
    public String id;
    public String bio;
    public ArrayList<String> following;

    public User(String name, String id, String bio) {
        this.name = name;
        this.id = id;
        this.bio = bio;
        this.following = new ArrayList<>();
    }

    public void follow(String username) {
        if (!following.contains(username)) {
            following.add(username);
        }
    }

    public boolean isFollowing(String username) {
        return following.contains(username);
    }

    public String followingToString() {
        if (following.isEmpty())
            return "";
        String result = following.get(0);
        for (int i = 1; i < following.size(); i++) {
            result = result + ";" + following.get(i);
        }
        return result;
    }
}