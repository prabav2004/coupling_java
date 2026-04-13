package loose_coupling;
public class Main {
    public static void main(String[] args) {
        Notification email = new EmailService();
        Order order1 = new Order(email);
        order1.placeOrder();
 
        Notification sms = new SMSService();
        Order order2 = new Order(sms);
        order2.placeOrder();
    }
}
