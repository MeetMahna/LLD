package moviebooking.payment;

public class CardPayment implements PaymentStrategy {

    @Override
    public PaymentResult pay(double amount) {
        return new PaymentResult(true, "Card payment successful");
    }
}
