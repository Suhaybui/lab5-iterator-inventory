public class Main {
    public static void main(String[] args) {

        Inventory inv = new Inventory();

        inv.addItem(new Item("Stick"));
        inv.addItem(new Item("Gem"));
        inv.addItem(new Item("Rope"));

        System.out.println("Before combination:");
        inv.display();

        inv.combineItems("Stick", "Gem");

        System.out.println("\nAfter combination:");
        inv.display();
    }
}
