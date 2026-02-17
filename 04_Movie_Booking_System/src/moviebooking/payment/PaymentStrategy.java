package moviebooking.payment;

public interface PaymentStrategy {
    PaymentResult pay(double amount);
}
