package loose_coupling.Payments;

public class Cash implements Payment{
    @Override
    public void pay(){
        System.out.println("Pay by cash...");
    }
}
