package loose_coupling.Payments;

public class Main {
    public static void main(String[] args) {
        Order o1 = new Order(new CreditCard());
        o1.placeOrder();
        Order o2 = new Order(new DebitCard());
        o2.placeOrder();
        Order o3 = new Order(new Cash());
        o3.placeOrder();
    }


}
