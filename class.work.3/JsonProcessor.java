import com.google.gson.Gson;
import java.nio.file.Files;
import java.nio.file.Paths;

public class JsonProcessor {
    public static void main(String[] args) {
        Gson gson = new Gson();
        
        try {
            // Чтение из Input.txt и десериализация
            String jsonInput = new String(Files.readAllBytes(Paths.get("Input.txt")));
            User user = gson.fromJson(jsonInput, User.class);
            
            // Создание нового объекта User (опционально)
            User newUser = new User("Jane Smith", 25, "jane@example.com");
            
            // Сериализация в JSON и запись в Output.txt
            String jsonOutput = gson.toJson(newUser);
            Files.write(Paths.get("Output.txt"), jsonOutput.getBytes());
            
            System.out.println("Готово! Проверьте файл Output.txt");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}