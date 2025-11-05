// Базовый класс Vehicle (Транспортное средство)
class Vehicle {
    // Принцип инкапсуляции - разные зоны видимости
    private String brand;          // private - доступ только внутри класса
    protected String model;        // protected - доступ в классе и подклассах
    public int year;              // public - доступ отовсюду
    String color;                 // default (package-private) - доступ в пакете
    
    // Конструктор
    public Vehicle(String brand, String model, int year, String color) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.color = color;
    }
    
    // Геттеры и сеттеры для private полей
    public String getBrand() {
        return brand;
    }
    
    public void setBrand(String brand) {
        this.brand = brand;
    }
    
    // Методы для демонстрации полиморфизма
    public void start() {
        System.out.println("Транспортное средство запускается");
    }
    
    public void stop() {
        System.out.println("Транспортное средство останавливается");
    }
    
    public void displayInfo() {
        System.out.println("Марка: " + brand + ", Модель: " + model + 
                          ", Год: " + year + ", Цвет: " + color);
    }
}

// Подкласс 1 - Car (Автомобиль)
class Car extends Vehicle {
    private int doors;
    
    public Car(String brand, String model, int year, String color, int doors) {
        super(brand, model, year, color); // вызов конструктора родителя
        this.doors = doors;
    }
    
    // Принцип полиморфизма - переопределение методов
    @Override
    public void start() {
        System.out.println("Автомобиль " + getBrand() + " " + model + " заводится ключом");
    }
    
    @Override
    public void stop() {
        System.out.println("Автомобиль " + getBrand() + " " + model + " останавливается с помощью тормозов");
    }
    
    // Специфичный метод для подкласса
    public void honk() {
        System.out.println("Автомобиль " + getBrand() + " сигналит: Би-бип!");
    }
    
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Количество дверей: " + doors);
    }
}

// Подкласс 2 - Motorcycle (Мотоцикл)
class Motorcycle extends Vehicle {
    private boolean hasSidecar;
    
    public Motorcycle(String brand, String model, int year, String color, boolean hasSidecar) {
        super(brand, model, year, color);
        this.hasSidecar = hasSidecar;
    }
    
    // Принцип полиморфизма - переопределение методов
    @Override
    public void start() {
        System.out.println("Мотоцикл " + getBrand() + " " + model + " заводится кнопкой");
    }
    
    @Override
    public void stop() {
        System.out.println("Мотоцикл " + getBrand() + " " + model + " останавливается, используя оба тормоза");
    }
    
    // Специфичный метод для подкласса
    public void wheelie() {
        System.out.println("Мотоцикл " + getBrand() + " делает вилли!");
    }
    
    public boolean hasSidecar() {
        return hasSidecar;
    }
    
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Есть коляска: " + (hasSidecar ? "Да" : "Нет"));
    }
}

// Подкласс 3 - ElectricCar (Электромобиль)
class ElectricCar extends Car {
    private int batteryCapacity;
    
    public ElectricCar(String brand, String model, int year, String color, int doors, int batteryCapacity) {
        super(brand, model, year, color, doors);
        this.batteryCapacity = batteryCapacity;
    }
    
    // Принцип полиморфизма - переопределение методов
    @Override
    public void start() {
        System.out.println("Электромобиль " + getBrand() + " " + model + " бесшумно включается");
    }
    
    @Override
    public void stop() {
        System.out.println("Электромобиль " + getBrand() + " " + model + " останавливается с рекуперативным торможением");
    }
    
    // Специфичный метод для подкласса
    public void charge() {
        System.out.println("Электромобиль " + getBrand() + " заряжается. Емкость батареи: " + batteryCapacity + " кВтч");
    }
    
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Емкость батареи: " + batteryCapacity + " кВтч");
    }
}

// Главный класс Main
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Демонстрация принципов ООП ===\n");
        
        // Создаем объекты разных классов
        Vehicle genericVehicle = new Vehicle("Неизвестно", "Неизвестно", 2020, "Серый");
        Car car = new Car("Toyota", "Camry", 2022, "Красный", 4);
        Motorcycle motorcycle = new Motorcycle("Harley-Davidson", "Sportster", 2021, "Черный", false);
        ElectricCar electricCar = new ElectricCar("Tesla", "Model 3", 2023, "Белый", 4, 75);
        
        // Демонстрация полиморфизма
        System.out.println("=== ПОЛИМОРФИЗМ ===");
        Vehicle[] vehicles = {genericVehicle, car, motorcycle, electricCar};
        
        for (Vehicle vehicle : vehicles) {
            vehicle.start();    // Одинаковый метод, разное поведение
            vehicle.stop();     // Одинаковый метод, разное поведение
            vehicle.displayInfo();
            System.out.println("---");
        }
        
        // Демонстрация специфичных методов
        System.out.println("=== СПЕЦИФИЧНЫЕ МЕТОДЫ ПОДКЛАССОВ ===");
        car.honk();
        motorcycle.wheelie();
        electricCar.charge();
        
        // Демонстрация инкапсуляции
        System.out.println("\n=== ИНКАПСУЛЯЦИЯ ===");
        System.out.println("Марка автомобиля через геттер: " + car.getBrand());
        car.setBrand("Honda");
        System.out.println("Новая марка автомобиля: " + car.getBrand());
        
        // Прямой доступ к public полю
        System.out.println("Год выпуска мотоцикла: " + motorcycle.year);
        
        // Доступ к protected полю через наследование
        System.out.println("Модель электромобиля: " + electricCar.model);
        
        // Демонстрация наследования
        System.out.println("\n=== НАСЛЕДОВАНИЕ ===");
        System.out.println("ElectricCar является Car: " + (electricCar instanceof Car));
        System.out.println("ElectricCar является Vehicle: " + (electricCar instanceof Vehicle));
        System.out.println("Car является Vehicle: " + (car instanceof Vehicle));
        
        // Дополнительная демонстрация с разными типами
        System.out.println("\n=== РАБОТА С РАЗНЫМИ ТИПАМИ ===");
        demonstrateOOPPrinciples(car);
        demonstrateOOPPrinciples(motorcycle);
        demonstrateOOPPrinciples(electricCar);
    }
    
    // Метод, демонстрирующий полиморфизм
    public static void demonstrateOOPPrinciples(Vehicle vehicle) {
        System.out.println("\n--- Работа с транспортным средством ---");
        vehicle.displayInfo();
        vehicle.start();
        vehicle.stop();
        
        // Проверка типа и вызов специфичных методов
        if (vehicle instanceof Car car) {
            car.honk();
        }
        if (vehicle instanceof Motorcycle moto) {
            moto.wheelie();
        }
        if (vehicle instanceof ElectricCar ev) {
            ev.charge();
        }
    }
}