package moviebooking.model;

import java.time.Instant;

public class Seat {

    private final String seatId;
    private SeatStatus status = SeatStatus.AVAILABLE;
    private String lockedBySession;
    private Instant lockTime;

    public Seat(String seatId) {
        this.seatId = seatId;
    }

    public synchronized boolean lock(String sessionId) {
        if (status != SeatStatus.AVAILABLE) return false;
        status = SeatStatus.TEMP_LOCKED;
        lockedBySession = sessionId;
        lockTime = Instant.now();
        return true;
    }

    public synchronized void unlock(String sessionId) {
        if (status == SeatStatus.TEMP_LOCKED &&
                lockedBySession.equals(sessionId)) {
            status = SeatStatus.AVAILABLE;
            lockedBySession = null;
            lockTime = null;
        }
    }

    public synchronized boolean book(String sessionId) {
        if (status == SeatStatus.TEMP_LOCKED &&
                lockedBySession.equals(sessionId)) {
            status = SeatStatus.BOOKED;
            return true;
        }
        return false;
    }

    public synchronized boolean isLockExpired(long timeoutSeconds) {
        return status == SeatStatus.TEMP_LOCKED &&
                Instant.now().minusSeconds(timeoutSeconds).isAfter(lockTime);
    }

    public String getSeatId() {
        return seatId;
    }

    public SeatStatus getStatus() {
        return status;
    }
}
