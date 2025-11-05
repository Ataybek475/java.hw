
import java.util.ArrayList;
import java.util.Random;

public class ex5_6 {
    private String name;
    private int coins;
    private int energy;
    private ArrayList<String> inventory;
    private Random random;
    
    public ex5_6(String name, int coins, int energy) {
        this.name = name;
        this.coins = coins;
        this.energy = energy;
        this.inventory = new ArrayList<>();
        this.random = new Random();
    }
    
    // Exercise 5 methods
    public void printStatus() {
        System.out.println("=== Hero Status ===");
        System.out.printf("Name: %s | Coins: %d | Energy: %d%n", name, coins, energy);
        System.out.print("Inventory: [");
        for (int i = 0; i < inventory.size(); i++) {
            System.out.print(inventory.get(i));
            if (i < inventory.size() - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
        System.out.println("-------------------");
    }
    
    public void addItem(String item) {
        inventory.add(item);
        System.out.println(name + " obtained: " + item);
    }
    
    public boolean hasItem(String item) {
        return inventory.contains(item);
    }
    
    // Exercise 6 methods
    public void run() {
        if (energy > 0) {
            int energyCost = random.nextInt(3) + 1;
            energy = Math.max(0, energy - energyCost);
            int coinsEarned = random.nextInt(3) + 1;
            coins += coinsEarned;
            System.out.printf("%s ran: -%d energy, +%d coins%n", name, energyCost, coinsEarned);
        } else {
            System.out.println(name + " is too tired to run!");
        }
    }
    
    public void work() {
        if (energy >= 2) {
            coins += 10;
            energy -= 2;
            System.out.printf("%s worked hard: +10 coins, -2 energy%n", name);
        } else {
            System.out.println(name + " is too tired to work!");
        }
    }
    
    public void rest() {
        energy = Math.min(20, energy + 5);
        System.out.printf("%s rested: +5 energy (now: %d)%n", name, energy);
    }
    
    public void buy(String item, int price) {
        if (coins >= price) {
            coins -= price;
            addItem(item);
            System.out.printf("%s bought %s for %d coins%n", name, item, price);
        } else {
            System.out.printf("Not enough coins to buy %s! Need %d, have %d%n", item, price, coins);
        }
    }
    
    // Getters
    public String getName() { return name; }
    public int getCoins() { return coins; }
    public int getEnergy() { return energy; }
    public ArrayList<String> getInventory() { return inventory; }
    public int getInventorySize() { return inventory.size(); }
}