import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Inventory {

    private List<Item> items;

    public Inventory() {
        this.items = new ArrayList<>();
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public void display() {
        System.out.println("Inventory: " + items);
    }

    public void combineItems(String name1, String name2) {
        boolean found1 = false;
        boolean found2 = false;

        Iterator<Item> iter = items.iterator();

        while (iter.hasNext()) {
            Item current = iter.next();

            if (current.getName().equals(name1)) {
                found1 = true;
                iter.remove();
            } else if (current.getName().equals(name2)) {
                found2 = true;
                iter.remove();
            }
        }

        if (found1 && found2) {
            System.out.println("Combining " + name1 + " + " + name2 + " → Magic Staff");
            items.add(new Item("Magic Staff"));
        } else {
            System.out.println("Combination failed — missing required items.");
        }
    }
}
