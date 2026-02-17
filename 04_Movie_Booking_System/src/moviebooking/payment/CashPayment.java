package moviebooking.payment;

public class CashPayment implements PaymentStrategy {

    @Override
    public PaymentResult pay(double amount) {
        return new PaymentResult(true, "Cash payment successful");
    }
}
