package lesson4;

import java.util.Scanner;
import java.util.Objects;

abstract class Product {
    private String name;
    private double price;
    private double nds;

    public Product(String name, double price, double nds) {
        setName(name);
        setPrice(price);
        setNds(nds);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название не может быть пустым.");
        }
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (!Double.isFinite(price) || price <= 0) {
            throw new IllegalArgumentException("Стоимость должна быть больше нуля.");
        }
        this.price = price;
    }

    public double getNds() {
        return nds;
    }

    public void setNds(double nds) {
        if (!Double.isFinite(nds) || nds < 0) {
            throw new IllegalArgumentException("НДС не может быть отрицательным.");
        }
        this.nds = nds;
    }

    public double calculate() {
        return (price / (100 + nds)) * 100;
    }

    public abstract String getDescription();

    @Override
    public String toString() {
        return "name='" + name + '\'' + ", price=" + price + ", nds=" + nds;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Product product = (Product) o;

        return Double.compare(price, product.price) == 0 &&
                Double.compare(nds, product.nds) == 0 &&
                Objects.equals(name, product.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, price, nds);
    }
}

class FoodProduct extends Product {
    private double weight;
    private int shelfLife;

    public FoodProduct(String name, double price, double nds, double weight, int shelfLife) {
        super(name, price, nds);
        setWeight(weight);
        setShelfLife(shelfLife);
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        if (!Double.isFinite(weight) || weight <= 0) {
            throw new IllegalArgumentException("Вес должен быть больше нуля.");
        }
        this.weight = weight;
    }

    public int getShelfLife() {
        return shelfLife;
    }

    public void setShelfLife(int shelfLife) {
        if (shelfLife <= 0) {
            throw new IllegalArgumentException("Срок хранения должен быть больше нуля.");
        }
        this.shelfLife = shelfLife;
    }

    @Override
    public String getDescription() {
        return String.format(
                "Продовольственный товар: %s%n" + "Стоимость с НДС: %.2f%n" + "НДС: %.2f%%%n" +
                        "Вес: %.2f кг%n" + "Срок хранения: %d дней%n" + "Стоимость без НДС: %.2f",
                getName(), getPrice(), getNds(), weight, shelfLife, calculate());
    }

    @Override
    public String toString() {
        return "FoodProduct{" + super.toString() + ", weight=" + weight + ", shelfLife=" + shelfLife + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!super.equals(o)) return false;
        FoodProduct product = (FoodProduct) o;
        return Double.compare(weight, product.weight) == 0 && shelfLife == product.shelfLife;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), weight, shelfLife);
    }
}

class ElectronicProduct extends Product {
    private String brand;
    private int warranty;

    public ElectronicProduct(String name, double price, double nds, String brand, int warranty) {
        super(name, price, nds);
        setBrand(brand);
        setWarranty(warranty);
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("Производитель не может быть пустым.");
        }
        this.brand = brand;
    }

    public int getWarranty() {
        return warranty;
    }

    public void setWarranty(int warranty) {
        if (warranty < 0) {
            throw new IllegalArgumentException("Гарантия не может быть отрицательной.");
        }
        this.warranty = warranty;
    }

    @Override
    public String getDescription() {
        return String.format(
                "Электронное устройство: %s%n" + "Стоимость с НДС: %.2f%n" + "НДС: %.2f%%%n" +
                        "Производитель: %s%n" + "Гарантия: %d месяцев%n" + "Стоимость без НДС: %.2f",
                getName(), getPrice(), getNds(), brand, warranty, calculate());
    }

    @Override
    public String toString() {
        return "ElectronicProduct{" + super.toString() + ", brand='" + brand + '\'' + ", warranty=" + warranty + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!super.equals(o)) return false;

        ElectronicProduct product = (ElectronicProduct) o;

        return warranty == product.warranty &&
                Objects.equals(brand, product.brand);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), brand, warranty);
    }
}

public class Task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean isRunning = true;

        while (isRunning) {
            showMenu();
            System.out.print("Выберите пункт меню: ");

            if (scanner.hasNextInt()) {
                int choice = scanner.nextInt();

                switch (choice) {
                    case 1 -> performCalculation(scanner);
                    case 2 -> showProgramInfo();
                    case 3 -> showDeveloperInfo();
                    case 4 -> demonstrateOOP();
                    case 5 -> {
                        isRunning = false;
                        System.out.println("Выход.");
                    }
                    default -> System.out.println(
                            "Ошибка: такого пункта нет.");
                }
            } else {
                System.out.println(
                        "Ошибка: нужно ввести ЧИСЛО (1-5).");
                scanner.next();
            }
        }

        scanner.close();
    }

    static void showMenu() {
        System.out.println("\n    ГЛАВНОЕ МЕНЮ    ");
        System.out.println("1. Выполнить расчёт");
        System.out.println("2. Информация о программе");
        System.out.println("3. Информация о разработчике");
        System.out.println("4. Демонстрация ООП");
        System.out.println("5. Выход");
    }

    static void performCalculation(Scanner scanner) {
        System.out.println("\n    ВЫЧИСЛЕНИЕ СТОИМОСТИ БЕЗ НДС    ");

        System.out.println("1. Продовольственный товар");
        System.out.println("2. Электронное устройство");

        int type = inputInt(scanner, "Выберите тип товара: ", 1);

        if (type != 1 && type != 2) {
            System.out.println("Ошибка: неизвестный тип товара.");
            return;
        }

        String name = inputString(scanner, "Введите название: ");

        double price = inputDouble(scanner, "Введите стоимость товара: ", false);
        double nds = inputDouble(scanner, "Введите НДС в процентах: ", true);

        Product product;

        if (type == 1) {
            double weight = inputDouble(scanner, "Введите вес товара (кг): ", false);
            int shelfLife = inputInt(scanner, "Введите срок хранения (дни): ", 1);

            product = new FoodProduct(name, price, nds, weight, shelfLife);
        } else {
            String brand = inputString(scanner, "Введите производителя: ");
            int warranty = inputInt(scanner, "Введите гарантию (месяцы): ", 0);

            product = new ElectronicProduct(name, price, nds, brand, warranty);
        }

        System.out.println("\n    РЕЗУЛЬТАТ    ");
        System.out.println(product.getDescription());
    }

    static String inputString(Scanner scanner, String message) {
        scanner.nextLine();

        while (true) {
            System.out.print(message);
            String value = scanner.nextLine();

            if (!value.isBlank()) {
                return value;
            }

            System.out.println("Ошибка: строка не может быть пустой.");
        }
    }

    static double inputDouble(Scanner scanner, String message, boolean allowZero) {
        while (true) {
            System.out.print(message);

            if (scanner.hasNextDouble()) {
                double value = scanner.nextDouble();

                if (Double.isFinite(value) &&
                        (allowZero ? value >= 0 : value > 0)) {
                    return value;
                }

                System.out.println(allowZero
                        ? "Ошибка: число должно быть неотрицательным."
                        : "Ошибка: число должно быть больше нуля.");
            } else {
                System.out.println("Ошибка: нужно ввести число.");
                scanner.next();
            }
        }
    }

    static int inputInt(Scanner scanner, String message, int min) {
        while (true) {
            System.out.print(message);

            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();

                if (value >= min) {
                    return value;
                }

                System.out.println("Ошибка: число должно быть не меньше " + min);
            } else {
                System.out.println("Ошибка: нужно ввести целое число.");
                scanner.next();
            }
        }
    }

    static void demonstrateOOP() {
        System.out.println("\n    ДЕМОНСТРАЦИЯ ООП    ");

        Product product1 = new FoodProduct("Молоко", 110, 10, 1, 7);
        Product product2 = new ElectronicProduct("Ноутбук", 60000, 20, "Lenovo", 24);
        Product product3 = new FoodProduct("Молоко", 110, 10, 1, 7);

        Product[] products = {product1, product2, product3};

        System.out.println("\nИнформация о товарах:");

        for (Product product : products) {
            System.out.println(product.getDescription());
            System.out.println("------------------------");
        }

        System.out.println("\ntoString");
        System.out.println(product1.toString());
        System.out.println(product2.toString());

        System.out.println("\nequals()");
        System.out.println("product1 == product3: " + (product1 == product3));
        System.out.println("product1.equals(product3): " + product1.equals(product3));
        System.out.println("product1.equals(product2): " + product1.equals(product2));

        System.out.println("\nhashCode()");
        System.out.println("product1: " + product1.hashCode());
        System.out.println("product2: " + product2.hashCode());
        System.out.println("product3: " + product3.hashCode());
        System.out.println("Хеш-коды равных объектов совпадают: " + (product1.hashCode() == product3.hashCode()));
    }

    static void showProgramInfo() {
        System.out.println("\n    О ПРОГРАММЕ    ");
        System.out.println(
                "Программа рассчитывает стоимость товаров без НДС.");
        System.out.println(
                "Поддерживаются продовольственные товары и электроника.");
        System.out.println(
                "Формула: стоимость без НДС = цена * 100 / (100 + НДС).");
        System.out.println(
                "Используются инкапсуляция, наследование и полиморфизм.");
    }

    static void showDeveloperInfo() {
        System.out.println("\n    О РАЗРАБОТЧИКЕ    ");
        System.out.println("Студент: Виталий Ахметгалеев;");
        System.out.println("Группа: РИ-250931.");
    }
}
