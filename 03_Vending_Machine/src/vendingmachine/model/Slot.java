package vendingmachine.model;

public class Slot {

    private final int slotNumber;
    private final int maxCapacity;

    private Item item;
    private int quantity;

    public Slot(int slotNumber, int maxCapacity) {
        this.slotNumber = slotNumber;
        this.maxCapacity = maxCapacity;
    }

    public void addItem(Item newItem, int qty) throws Exception {
        validateNewItem(newItem, qty);

        if (item == null || quantity == 0) {
            if (qty > maxCapacity) {
                throw new Exception("Exceeds slot capacity");
            }
            item = newItem;
            quantity = qty;
            return;
        }

        if (!item.equals(newItem)) {
            throw new Exception("Slot already has a different item");
        }

        if (quantity + qty > maxCapacity) {
            throw new Exception("Exceeds slot capacity");
        }

        quantity += qty;
    }

    private void validateNewItem(Item newItem, int qty) throws Exception {
        if (qty <= 0) {
            throw new Exception("Quantity must be positive");
        }
        if (newItem == null) {
            throw new Exception("Should be non-null item");
        }
    }

    public boolean hasItem() {
        return item != null && quantity > 0;
    }

    public Item dispense() {
        if (!hasItem()) {
            return null;
        }
        quantity--;
        return item;
    }

    public int getSlotNumber() {
        return slotNumber;
    }

    public Item getItem() {
        return item;
    }

    public int getQuantity() {
        return quantity;
    }
}
