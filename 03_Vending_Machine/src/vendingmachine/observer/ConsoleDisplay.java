package vendingmachine.observer;

public class ConsoleDisplay implements DisplayListener {

    @Override
    public void onMessage(String message) {
        System.out.println("[DISPLAY] " + message);
    }
}
