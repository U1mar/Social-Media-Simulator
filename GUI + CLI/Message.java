public class Message extends Activity implements Displayable {

    public String sender;
    public String receiver;
    public String text;

    public Message(String sender, String receiver, String text, long timestamp) {
        super(sender, timestamp);
        this.sender = sender;
        this.receiver = receiver;
        this.text = text;
    }

    @Override
    public void display() {
        System.out.println(sender + " -> " + receiver + ": " + text);
    }
}