// LOAD phase TXT file -> DataStore
// SAVE: DataStore -> TXT file

import java.io.*;

public class FileManager {

    public static void loadUsers(String filepath) {
        try {
            BufferedReader r = new BufferedReader(new FileReader(filepath));
            r.readLine();
            String line;
            while ((line = r.readLine()) != null) {
                if (line.trim().isEmpty())
                    continue;
                String[] p = line.split(",");
                User u = new User(p[0], p[1], p[2]);
                if (p.length >= 4 && !p[3].trim().isEmpty()) {
                    for (String f : p[3].split(";")) {
                        u.following.add(f.trim());
                    }
                }
                DataStore.users.add(u);
            }
            r.close();
        } catch (IOException e) {
            System.out.println("Error loading users: " + e.getMessage());
        }
    }

    public static void loadPosts(String filepath) {
        try {
            BufferedReader r = new BufferedReader(new FileReader(filepath));
            r.readLine();
            String line;
            while ((line = r.readLine()) != null) {
                if (line.trim().isEmpty())
                    continue;
                String[] p = line.split(",");
                int postId = Integer.parseInt(p[0].trim());
                String user = p[1].trim();
                String postText = p[2].trim();
                int likes = Integer.parseInt(p[3].trim());
                long timestamp = Long.parseLong(p[4].trim());
                DataStore.posts.add(new Post(postId, user, postText, likes, timestamp));
            }
            r.close();
        } catch (IOException e) {
            System.out.println("Error loading posts: " + e.getMessage());
        }
    }


    public static void loadComments(String filepath) {
        try {
            BufferedReader r = new BufferedReader(new FileReader(filepath));
            r.readLine(); 
            String line;
            while ((line = r.readLine()) != null) {
                if (line.trim().isEmpty())
                    continue;
                String[] p = line.split(",");
                DataStore.comments.add(new String[] { p[0].trim(), p[1].trim(), p[2].trim() });
            }
            r.close();
        } catch (IOException e) {
            System.out.println("Error loading comments: " + e.getMessage());
        }
    }


    public static void loadMessages(String filepath) {
        try {
            BufferedReader r = new BufferedReader(new FileReader(filepath));
            r.readLine(); 
            String line;
            while ((line = r.readLine()) != null) {
                if (line.trim().isEmpty())
                    continue;
                String[] p = line.split(",");
                long timestamp = Long.parseLong(p[3].trim());
                DataStore.messages.add(new Message(p[0].trim(), p[1].trim(), p[2].trim(), timestamp));
            }
            r.close();
        } catch (IOException e) {
            System.out.println("Error loading messages: " + e.getMessage());
        }
    }


    public static void loadNotifications(String filepath) {
        try {
            BufferedReader r = new BufferedReader(new FileReader(filepath));
            r.readLine();
            String line;
            while ((line = r.readLine()) != null) {
                if (line.trim().isEmpty())
                    continue;
                String[] p = line.split(",");
                long ts = Long.parseLong(p[3].trim());
                DataStore.notifications.add(new Notification(p[0].trim(), p[1].trim(), p[2].trim(), ts));
            }
            r.close();
        } catch (IOException e) {
            System.out.println("Error loading notifications: " + e.getMessage());
        }
    }


    public static void saveUsers(String filepath) {
        try {
            BufferedWriter w = new BufferedWriter(new FileWriter(filepath));
            w.write("Name,id,bio,following");
            w.newLine();
            for (User u : DataStore.users) {
                w.write(u.name + "," + u.id + "," + u.bio + "," + u.followingToString());
                w.newLine();
            }
            w.close();
        } catch (IOException e) {
            System.out.println("Error saving users: " + e.getMessage());
        }
    }

    public static void savePosts(String filepath) {
        try {
            BufferedWriter w = new BufferedWriter(new FileWriter(filepath));
            w.write("postID,user,postText,likes,timestamp");
            w.newLine();
            for (Post p : DataStore.posts) {
                w.write(p.postId + "," + p.username + "," + p.content + "," + p.likes + "," + p.timestamp);
                w.newLine();
            }
            w.close();
        } catch (IOException e) {
            System.out.println("Error saving posts: " + e.getMessage());
        }
    }

    public static void saveComments(String filepath) {
        try {
            BufferedWriter w = new BufferedWriter(new FileWriter(filepath));
            w.write("postID,userToComment,commentText");
            w.newLine();
            for (String[] c : DataStore.comments) {
                w.write(c[0] + "," + c[1] + "," + c[2]);
                w.newLine();
            }
            w.close();
        } catch (IOException e) {
            System.out.println("Error saving comments: " + e.getMessage());
        }
    }


    public static void saveMessages(String filepath) {
        try {
            BufferedWriter w = new BufferedWriter(new FileWriter(filepath));
            w.write("sender,receiver,message,timestamps");
            w.newLine();
            for (Message m : DataStore.messages) {
                w.write(m.sender + "," + m.receiver + "," + m.text + "," + m.timestamp);
                w.newLine();
            }
            w.close();
        } catch (IOException e) {
            System.out.println("Error saving messages: " + e.getMessage());
        }
    }


    public static void saveNotifications(String filepath) {
        try {
            BufferedWriter w = new BufferedWriter(new FileWriter(filepath));
            w.write("username,type,message,timestamp");
            w.newLine();
            for (Notification n : DataStore.notifications) {
                w.write(n.username + "," + n.type + "," + n.message + "," + n.timestamp);
                w.newLine();
            }
            w.close();
        } catch (IOException e) {
            System.out.println("Error saving notifications: " + e.getMessage());
        }
    }
}
