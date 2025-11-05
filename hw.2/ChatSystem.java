import java.util.ArrayList;
import java.util.regex.Pattern;

// Базовый класс User
class User {
    private String username;
    private ArrayList<String> messages;
    
    // Конструктор
    public User(String username) {
        this.username = username;
        this.messages = new ArrayList<>();
    }
    
    // Геттер для имени пользователя
    public String getUsername() {
        return username;
    }
    
    // Метод для отправки сообщения
    public void sendMessage(String message) {
        String filteredMessage = filterMessage(message);
        messages.add(filteredMessage);
        System.out.println(username + " отправил(а): " + filteredMessage);
    }
    
    // Метод для вывода всех сообщений
    public void printMessages() {
        System.out.println("\n--- Сообщения пользователя " + username + " ---");
        for (String message : messages) {
            System.out.println(message);
        }
    }
    
    // Метод для фильтрации плохих слов с использованием Regex
    public String filterMessage(String message) {
        // Заменяем плохие слова на **
        String filtered = message.replaceAll("(?i)f\\*ck", "**")
                               .replaceAll("(?i)b\\]*ch", "**")
                               .replaceAll("(?i)sh\\*t", "**")
                               .replaceAll("(?i)d\\*mn", "**");
        return filtered;
    }
    
    // Метод для анализа сообщения
    public void analyzeMessage(String message) {
        System.out.println("\n--- Анализ сообщения: \"" + message + "\" ---");
        
        // Длина сообщения
        int length = message.length();
        System.out.println("Длина сообщения: " + length + " символов");
        
        // Количество слов
        String[] words = message.split("\\s+");
        int wordCount = words.length;
        System.out.println("Количество слов: " + wordCount);
        
        // Проверка заглавной буквы в начале
        boolean startsWithCapital = !message.isEmpty() && Character.isUpperCase(message.charAt(0));
        System.out.println("Начинается с заглавной буквы: " + startsWithCapital);
        
        // Дополнительный анализ: количество предложений
        int sentenceCount = message.split("[.!?]+").length;
        System.out.println("Количество предложений: " + sentenceCount);
    }
}

// Класс Admin, наследующий от User
class Admin extends User {
    
    // Конструктор
    public Admin(String username) {
        super(username);
    }
    
    // Переопределенный метод отправки сообщения
    @Override
    public void sendMessage(String message) {
        String filteredMessage = filterMessage(message);
        String adminMessage = "[ADMIN] " + filteredMessage;
        
        // Используем рефлексию для доступа к protected полю messages
        // В реальном коде лучше сделать messages protected или использовать геттер
        try {
            java.lang.reflect.Field messagesField = User.class.getDeclaredField("messages");
            messagesField.setAccessible(true);
            ArrayList<String> messages = (ArrayList<String>) messagesField.get(this);
            messages.add(adminMessage);
        } catch (Exception e) {
            // Альтернативный способ - сохранить через super
            System.out.println(getUsername() + " отправил(а): " + adminMessage);
            return;
        }
        
        System.out.println(getUsername() + " отправил(а): " + adminMessage);
    }
}

// Главный класс
public class ChatSystem {
    public static void main(String[] args) {
        System.out.println("=== Система фильтрации и анализа чата ===\n");
        
        // Создаем ArrayList пользователей
        ArrayList<User> users = new ArrayList<>();
        
        // Создаем обычных пользователей и администратора
        User u1 = new User("Алиса");
        User u2 = new User("Боб");
        Admin a1 = new Admin("Модератор");
        
        // Добавляем пользователей в список
        users.add(u1);
        users.add(u2);
        users.add(a1);
        
        // Симулируем чат - пользователи отправляют сообщения
        System.out.println("=== Отправка сообщений в чате ===");
        
        u1.sendMessage("Привет всем! Как ваши дела?");
        u2.sendMessage("Этот чат просто f*cking awesome!");
        a1.sendMessage("Пожалуйста, соблюдайте правила общения");
        
        u1.sendMessage("Я люблю программирование на Java");
        u2.sendMessage("Иногда все бывает sh*t, но это нормально");
        a1.sendMessage("Напоминаю: не используйте плохие слова");
        
        u2.sendMessage("Извините, больше не буду b]*ch around");
        u1.sendMessage("Спасибо за понимание, модератор!");
        
        // Выводим все сообщения каждого пользователя
        System.out.println("\n=== Все сообщения пользователей ===");
        for (User user : users) {
            user.printMessages();
        }
        
        // Анализируем несколько тестовых сообщений
        System.out.println("\n=== Анализ сообщений ===");
        
        // Тестовые сообщения для анализа
        String[] testMessages = {
            "Hello world! This is a test.",
            "java programming is fun",
            "Привет! Как твои дела?",
            "this message starts with lowercase",
            "Еще одно тестовое сообщение для анализа."
        };
        
        for (String message : testMessages) {
            u1.analyzeMessage(message);
        }
        
        // Демонстрация фильтрации плохих слов
        System.out.println("\n=== Демонстрация фильтрации плохих слов ===");
        String[] badMessages = {
            "This is f*cking ridiculous!",
            "Don't be such a b]*ch",
            "What the sh*t is going on?",
            "D*mn, that was close!"
        };
        
        for (String message : badMessages) {
            String filtered = u1.filterMessage(message);
            System.out.println("Оригинал: " + message);
            System.out.println("Отфильтровано: " + filtered);
            System.out.println("---");
        }
        
        // Статистика чата
        System.out.println("\n=== Статистика чата ===");
        System.out.println("Всего пользователей: " + users.size());
        int totalMessages = 0;
        for (User user : users) {
            try {
                java.lang.reflect.Field messagesField = User.class.getDeclaredField("messages");
                messagesField.setAccessible(true);
                ArrayList<String> messages = (ArrayList<String>) messagesField.get(user);
                totalMessages += messages.size();
                System.out.println(user.getUsername() + ": " + messages.size() + " сообщений");
            } catch (Exception e) {
                System.out.println(user.getUsername() + ": невозможно подсчитать сообщения");
            }
        }
        System.out.println("Всего сообщений: " + totalMessages);
    }
}