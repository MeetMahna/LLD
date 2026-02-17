package moviebooking.model;

import java.util.*;

public class Screen {

    private final String screenId;
    private final List<Show> shows = new ArrayList<>();

    public Screen(String screenId) {
        this.screenId = screenId;
    }

    public void addShow(Show show) {
        shows.add(show);
    }

    public List<Show> getShows() {
        return shows;
    }
}
