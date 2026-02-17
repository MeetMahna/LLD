package moviebooking.manager;

import moviebooking.model.*;
import moviebooking.payment.*;

import java.util.*;
import java.util.concurrent.*;

public class BookingManager {

    private final Map<String, BookingSession> sessions = new ConcurrentHashMap<>();
    private static final long SESSION_TIMEOUT = 30;

    public BookingSession startSession(User user, Show show) {
        String sessionId = UUID.randomUUID().toString();
        BookingSession session = new BookingSession(sessionId, user, show);
        sessions.put(sessionId, session);
        return session;
    }

    public boolean processPaymentAndConfirm(
            String sessionId,
            double amount,
            PaymentStrategy paymentStrategy) {

        BookingSession session = sessions.get(sessionId);
        if (session == null) return false;

        PaymentResult result = paymentStrategy.pay(amount);
        System.out.println(result.getMessage());

        if (!result.isSuccess()) {
            session.releaseLocks();
            sessions.remove(sessionId);
            return false;
        }

        session.confirmBooking();
        sessions.remove(sessionId);
        return true;
    }

    public void cleanupExpiredSessions() {
        for (BookingSession session : sessions.values()) {
            if (session.isExpired(SESSION_TIMEOUT)) {
                session.releaseLocks();
                sessions.remove(session.getSessionId());
            }
        }
    }
}
