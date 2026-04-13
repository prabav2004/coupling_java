package loose_coupling.Payments;

public class Order {
    Payment payment;

    public Order(Payment payment){
        this.payment = payment;
    }
    void placeOrder(){
        payment.pay();
    }

    
}
