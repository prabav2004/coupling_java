package loose_coupling;
public class Order {
    Notification ser;
 
    Order(Notification ser) {
        this.ser = ser;
    }
 
    void placeOrder() {
        ser.send();
    }
}
