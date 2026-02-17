package moviebooking;

import moviebooking.manager.BookingManager;
import moviebooking.model.*;
import moviebooking.payment.*;

import java.util.concurrent.*;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        Theatre theatre = new Theatre("PVR");
        Screen screen = new Screen("Screen-1");
        Show show = new Show("Show-101", 5);

        screen.addShow(show);
        theatre.addScreen(screen);

        BookingManager bookingManager = new BookingManager();

        ScheduledExecutorService scheduler =
                Executors.newSingleThreadScheduledExecutor();

        scheduler.scheduleAtFixedRate(
                bookingManager::cleanupExpiredSessions,
                5, 5, TimeUnit.SECONDS
        );

        User user1 = new User("U1");

        System.out.println("\nUser starts booking session...");
        BookingSession session =
                bookingManager.startSession(user1, show);

        System.out.println("Lock S1: " + session.lockSeat("S1"));
        System.out.println("Lock S2: " + session.lockSeat("S2"));

        PaymentStrategy payment = new UPIPayment();

        System.out.println("\nProcessing payment...");
        bookingManager.processPaymentAndConfirm(
                session.getSessionId(),
                500,
                payment
        );

        System.out.println("\nFinal seat status:");
        for (Seat seat : show.getAllSeats()) {
            System.out.println(seat.getSeatId() + " -> " + seat.getStatus());
        }

        scheduler.shutdown();
    }
}
