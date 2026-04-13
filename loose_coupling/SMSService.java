package loose_coupling;
public class SMSService implements Notification {
    @Override
    public void send() {
        System.out.println("Sending SMS notification...");
    }
}
