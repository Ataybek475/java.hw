public class ex3 {
    public static void main(String[] args) {
        int target = 50; // Sword price
        int monthlyIncome = 7;
        int bonusMonth = 4;
        int bonusAmount = 10;
        
        int totalCoins = 0;
        int months = 0;
        
        System.out.println("Month | Coins total");
        System.out.println("------+-------------");
        
        while (totalCoins < target) {
            months++;
            totalCoins += monthlyIncome;
            
            if (months % bonusMonth == 0) {
                totalCoins += bonusAmount;
            }
            
            System.out.printf("%5d | %11d%n", months, totalCoins);
        }
        
        System.out.printf("%nIt will take %d months to buy the sword!%n", months);
    }
}