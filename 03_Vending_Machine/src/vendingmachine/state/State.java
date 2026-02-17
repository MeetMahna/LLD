package vendingmachine.state;

public interface State {
    void insertMoney(int amount);
    void selectSlot(int slotNumber);
    void cancel();
}
