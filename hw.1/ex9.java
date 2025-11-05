import java.util.Scanner;

public class ex9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ex5_6 hero = new ex5_6("Alex", 0, 10);
        ex7 shop = new ex7();
        
        System.out.println("=== HERO'S QUEST ===");
        System.out.println("Goal: Buy Sword of Victory and at least 2 other items!");
        System.out.println();
        
        shop.printCatalog();
        
        boolean gameRunning = true;
        int rounds = 0;
        
        while (gameRunning) {
            rounds++;
            System.out.println("--- Round " + rounds + " ---");
            hero.printStatus();
            
            System.out.println("Choose action:");
            System.out.println("1=Run 2=Work 3=Rest 4=Buy 5=Inventory");
            System.out.print("> ");
            
            int choice = scanner.nextInt();
            
            switch (choice) {
                case 1:
                    hero.run();
                    break;
                case 2:
                    hero.work();
                    break;
                case 3:
                    hero.rest();
                    break;
                case 4:
                    shop.printCatalog();
                    System.out.print("Enter item number to buy: ");
                    int itemNumber = scanner.nextInt();
                    shop.sell(hero, itemNumber);
                    break;
                case 5:
                    hero.printStatus();
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
            
            // Check win condition
            if (hero.hasItem("Sword of Victory") && hero.getInventorySize() >= 3) {
                System.out.println();
                System.out.println("🎉 CONGRATULATIONS! 🎉");
                System.out.println("You completed the quest!");
                System.out.println("You bought the Sword of Victory and " + (hero.getInventorySize() - 1) + " other items!");
                System.out.println("Total rounds: " + rounds);
                gameRunning = false;
            }
            
            System.out.println();
        }
        
        scanner.close();
    }
}