public class App {
    public static void main(String[] args) throws Exception {
        Inventory inventory = new Inventory();

        Item item = new Item("Bike", 10 );
        Fruit fruit = new Fruit("Apple", 10, "Fuji");
        Weapon weapon = new Weapon("Sword", 2, 50);
        
        inventory.addItem(item);
        inventory.addItem(fruit);
        inventory.addItem(weapon);
        inventory.displayItems();
        
    }
}
