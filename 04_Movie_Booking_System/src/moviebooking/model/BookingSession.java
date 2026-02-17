package moviebooking.model;

import java.time.Instant;
import java.util.*;

public class BookingSession {

    private final String sessionId;
    private final User user;
    private final Show show;
    private final List<Seat> lockedSeats = new ArrayList<>();
    private final Instant createdAt = Instant.now();

    public BookingSession(String sessionId, User user, Show show) {
        this.sessionId = sessionId;
        this.user = user;
        this.show = show;
    }

    public boolean lockSeat(String seatId) {
        Seat seat = show.getSeat(seatId);
        if (seat != null && seat.lock(sessionId)) {
            lockedSeats.add(seat);
            return true;
        }
        return false;
    }

    public void confirmBooking() {
        for (Seat seat : lockedSeats) {
            seat.book(sessionId);
        }
    }

    public void releaseLocks() {
        for (Seat seat : lockedSeats) {
            seat.unlock(sessionId);
        }
    }

    public boolean isExpired(long timeoutSeconds) {
        return Instant.now()
                .minusSeconds(timeoutSeconds)
                .isAfter(createdAt);
    }

    public String getSessionId() {
        return sessionId;
    }
}
