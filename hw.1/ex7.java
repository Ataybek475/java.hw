import java.util.ArrayList;

public class ex7 {
    private ArrayList<ShopItem> catalog;
    
    public ex7() {
        catalog = new ArrayList<>();
        // Initialize with some items
        catalog.add(new ShopItem("Bread", 5));
        catalog.add(new ShopItem("Potion", 12));
        catalog.add(new ShopItem("Sword", 50));
        catalog.add(new ShopItem("Shield", 30));
        catalog.add(new ShopItem("Sword of Victory", 50));
    }
    
    public void printCatalog() {
        System.out.println("=== Shop Catalog ===");
        System.out.printf("%-3s | %-15s | %5s%n", "No", "Item", "Price");
        System.out.println("-----+-----------------+-------");
        for (int i = 0; i < catalog.size(); i++) {
            ShopItem item = catalog.get(i);
            System.out.printf("%-3d | %-15s | %5d%n", i + 1, item.getName(), item.getPrice());
        }
        System.out.println();
    }
    
    public void sell(ex5_6 ex5_6, int itemIndex) {
        if (itemIndex >= 1 && itemIndex <= catalog.size()) {
            ShopItem item = catalog.get(itemIndex - 1);
            ex5_6.buy(item.getName(), item.getPrice());
        } else {
            System.out.println("Invalid item number!");
        }
    }
    
    public ShopItem getItem(int index) {
        if (index >= 0 && index < catalog.size()) {
            return catalog.get(index);
        }
        return null;
    }
    
    public int getCatalogSize() {
        return catalog.size();
    }
}

class ShopItem {
    private String name;
    private int price;
    
    public ShopItem(String name, int price) {
        this.name = name;
        this.price = price;
    }
    
    public String getName() { return name; }
    public int getPrice() { return price; }
}