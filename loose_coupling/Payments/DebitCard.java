package loose_coupling.Payments;

public class DebitCard implements Payment{
    @Override
    public void pay(){
        System.out.println("Pay by debit card...");
    }
}
