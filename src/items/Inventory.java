package items;

import java.util.ArrayList;
import java.util.List;

public class Inventory {
    private final List<Item> items = new ArrayList<>();

    public void addItem(Item item) {
        if (item != null) items.add(item);
    }

    public List<Item> getItems() {
        return items;
    }

    public List<Item> getAvailableItems() {
        List<Item> available = new ArrayList<>();
        for (Item item : items) {
            if (!item.isConsumed()) {
                available.add(item);
            }
        }
        return available;
    }

    public boolean hasAvailableItems() {
        return !getAvailableItems().isEmpty();
    }
}