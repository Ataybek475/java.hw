// Абстрактный класс Payment
abstract class Payment {
    protected double amount;
    protected String currency;
    
    public Payment(double amount, String currency) {
        this.amount = amount;
        this.currency = currency;
    }
    
    // Абстрактный метод для обработки платежа
    public abstract void processPayment();
    
    // Общие методы для всех платежей
    protected void validateData() {
        System.out.println("Проверка данных платежа...");
    }
    
    protected void confirmPayment() {
        System.out.println("Платеж успешно завершен!");
    }
}

// Интерфейс для возвратных платежей
interface Refundable {
    void processRefund();
}

// Класс для платежей кредитной картой
class CreditCardPayment extends Payment {
    private String cardNumber;
    private String expiryDate;
    private String cvv;
    
    public CreditCardPayment(double amount, String currency, String cardNumber, String expiryDate, String cvv) {
        super(amount, currency);
        this.cardNumber = cardNumber;
        this.expiryDate = expiryDate;
        this.cvv = cvv;
    }
    
    @Override
    public void processPayment() {
        System.out.println("=== Обработка платежа по кредитной карте ===");
        validateData();
        validateCard();
        processTransaction();
        confirmPayment();
    }
    
    private void validateCard() {
        System.out.println("Проверка данных карты: " + maskCardNumber(cardNumber));
    }
    
    private void processTransaction() {
        System.out.println("Обработка транзакции через банк-эквайер...");
    }
    
    private String maskCardNumber(String cardNumber) {
        return "**** **** **** " + cardNumber.substring(cardNumber.length() - 4);
    }
}

// Класс для платежей через PayPal
class PayPalPayment extends Payment implements Refundable {
    private String email;
    private String transactionId;
    
    public PayPalPayment(double amount, String currency, String email) {
        super(amount, currency);
        this.email = email;
    }
    
    @Override
    public void processPayment() {
        System.out.println("=== Обработка платежа через PayPal ===");
        validateData();
        authenticateUser();
        processPayPalTransaction();
        confirmPayment();
    }
    
    @Override
    public void processRefund() {
        System.out.println("=== Обработка возврата через PayPal ===");
        System.out.println("Инициация возврата средств на счет: " + email);
        System.out.println("Сумма возврата: " + amount + " " + currency);
        System.out.println("Возврат успешно обработан!");
    }
    
    private void authenticateUser() {
        System.out.println("Аутентификация пользователя PayPal: " + email);
    }
    
    private void processPayPalTransaction() {
        System.out.println("Обработка транзакции через PayPal API...");
        this.transactionId = generateTransactionId();
        System.out.println("ID транзакции: " + transactionId);
    }
    
    private String generateTransactionId() {
        return "PP" + System.currentTimeMillis();
    }
}

// Демонстрационный класс
public class PaymentSystem {
    public static void main(String[] args) {
        System.out.println("=== Демонстрация платежной системы ===\n");
        
        // Создаем платежи разных типов
        Payment creditCardPayment = new CreditCardPayment(1500.0, "RUB", "1234567812345678", "12/25", "123");
        Payment paypalPayment = new PayPalPayment(75.50, "USD", "user@example.com");
        
        // Обрабатываем платежи
        creditCardPayment.processPayment();
        System.out.println();
        
        paypalPayment.processPayment();
        System.out.println();
        
        // Демонстрируем возврат для PayPal
        Refundable refundablePayment = (PayPalPayment) paypalPayment;
        refundablePayment.processRefund();
        
        // Дополнительная демонстрация полиморфизма
        System.out.println("\n=== Демонстрация полиморфизма ===");
        Payment[] payments = {
            new CreditCardPayment(2000.0, "RUB", "8765432187654321", "06/26", "456"),
            new PayPalPayment(100.0, "EUR", "customer@shop.com")
        };
        
        for (Payment payment : payments) {
            payment.processPayment();
            System.out.println("---");
            
            // Проверяем поддержку возврата
            if (payment instanceof Refundable) {
                Refundable refundable = (Refundable) payment;
                refundable.processRefund();
            }
            System.out.println();
        }
    }
}