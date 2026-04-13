package loose_coupling;
public class EmailService implements Notification{
	@Override
    public void send() {
        System.out.println("Sending email notification...");
    }
}
