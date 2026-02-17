package moviebooking.payment;

public class UPIPayment implements PaymentStrategy {

    @Override
    public PaymentResult pay(double amount) {
        return new PaymentResult(true, "UPI payment successful");
    }
}
