public class Notification extends Activity implements Displayable {

    public String type;
    public String message;
    public boolean isRead;

    public Notification(String username, String type, String message, long timestamp) {
        super(username, timestamp);
        this.type = type;
        this.message = message;
        this.isRead = false;
    }

    @Override
    public void display() {
        System.out.println(type + " - " + message);
    }
}