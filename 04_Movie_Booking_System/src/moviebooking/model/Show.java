package moviebooking.model;

import java.util.*;

public class Show {

    private final String showId;
    private final Map<String, Seat> seats = new HashMap<>();

    public Show(String showId, int seatCount) {
        this.showId = showId;
        for (int i = 1; i <= seatCount; i++) {
            seats.put("S" + i, new Seat("S" + i));
        }
    }

    public Seat getSeat(String seatId) {
        return seats.get(seatId);
    }

    public Collection<Seat> getAllSeats() {
        return seats.values();
    }

    public String getShowId() {
        return showId;
    }
}
