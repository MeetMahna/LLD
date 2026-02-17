package moviebooking.model;

import java.util.*;

public class Theatre {

    private final String theatreId;
    private final List<Screen> screens = new ArrayList<>();

    public Theatre(String theatreId) {
        this.theatreId = theatreId;
    }

    public void addScreen(Screen screen) {
        screens.add(screen);
    }
}
