import java.util.Random;

public class ex4 {
    public static void main(String[] args) {
        Random random = new Random();
        int energy = 20;
        int lap = 0;
        
        while (energy > 0) {
            lap++;
            int energyCost = random.nextInt(3) + 1; // 1-3 energy
            energy -= energyCost;
            
            System.out.printf("Lap %d | -%d energy | Energy left: %d", lap, energyCost, energy);
            
            if (lap % 5 == 0) {
                energy += 2;
                System.out.print(" | Adrenaline boost! +2 energy");
            }
            
            System.out.println();
            
            if (energy <= 0) {
                System.out.println("Training completed! Total laps: " + lap);
                break;
            }
        }
    }
}