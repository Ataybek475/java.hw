import java.util.Random;

public class ex8 {
    public static void main(String[] args) {
        ex5_6 hero1 = new ex5_6("Alex", 20, 15);
        ex5_6 hero2 = new ex5_6("Mila", 20, 15);
        
        Random random = new Random();
        ex7 shop = new ex7();
        
        System.out.println("=== HERO COMPETITION ===");
        System.out.println("Starting competition between " + hero1.getName() + " and " + hero2.getName());
        System.out.println();
        
        for (int round = 1; round <= 10; round++) {
            System.out.println("--- Round " + round + " ---");
            
            // Hero 1 action
            performRandomAction(hero1, shop, random);
            
            // Hero 2 action  
            performRandomAction(hero2, shop, random);
            
            System.out.println();
        }
        
        // Determine winner
        System.out.println("=== FINAL RESULTS ===");
        hero1.printStatus();
        hero2.printStatus();
        
        int hero1Score = hero1.getCoins() + (hero1.getInventorySize() * 10);
        int hero2Score = hero2.getCoins() + (hero2.getInventorySize() * 10);
        
        if (hero1Score > hero2Score) {
            System.out.printf("Winner: %s with %d items and %d coins!%n", 
                hero1.getName(), hero1.getInventorySize(), hero1.getCoins());
        } else if (hero2Score > hero1Score) {
            System.out.printf("Winner: %s with %d items and %d coins!%n", 
                hero2.getName(), hero2.getInventorySize(), hero2.getCoins());
        } else {
            System.out.println("It's a tie!");
        }
    }
    
    private static void performRandomAction(ex5_6 hero, ex7 shop, Random random) {
        int action = random.nextInt(4);
        
        switch (action) {
            case 0:
                hero.run();
                break;
            case 1:
                hero.work();
                break;
            case 2:
                hero.rest();
                break;
            case 3:
                if (shop.getCatalogSize() > 0) {
                    int itemIndex = random.nextInt(shop.getCatalogSize()) + 1;
                    shop.sell(hero, itemIndex);
                }
                break;
        }
    }
}