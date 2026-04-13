package loose_coupling.Payments;

public class CreditCard implements Payment{
    @Override
    public void pay(){
        System.out.println("Pay by credit card...");
    }
}
