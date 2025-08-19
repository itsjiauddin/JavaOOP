public class Weapon extends Item {
    private int damage;

    public Weapon(String name, int quantity, int damage) {
        super(name, quantity);
        this.damage = damage;
    }

    public int getDamage(){
        return damage;
    }

    @Override
    public String toString(){
        return "Weapon: " + getName() + " Quantity: " + getQuantity() + " Damage: " + damage ;
    }
}
