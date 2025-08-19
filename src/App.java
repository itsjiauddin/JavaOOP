public class App {
    public static void main(String[] args) throws Exception {
        Inventory inventory = new Inventory();
        Item item1 = new Item("Apple", 10);
        Item item2 = new Item("Banana", 20);
        
        inventory.addItem(item1);
        inventory.addItem(item2);
        inventory.displayItems();
        
    }
}
